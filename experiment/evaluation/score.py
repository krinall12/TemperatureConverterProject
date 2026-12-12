#!/usr/bin/env python3
"""Score one implementation: visible, hidden (raw), hidden (corrected); complexity and size."""
import sys, os, subprocess, shutil, glob, re, json
sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)), "..", "harness"))
from common import ROOT, SHIM, SEP, BUILD, ensure_shim
EV=os.path.join(ROOT,"experiment","evaluation")
SUITES={"visible":os.path.join(BUILD,"visible_suite"),"hidden_raw":os.path.join(ROOT,"hidden-tests"),
        "hidden_corrected":os.path.join(EV,"hidden-tests-corrected"),"spec":os.path.join(EV,"spec-example-tests")}
def run(impl, tests_dir, tag):
    out=os.path.join(BUILD,"score_"+tag); shutil.rmtree(out,ignore_errors=True); os.makedirs(out)
    srcs=[impl,os.path.join(ROOT,"src","main","java","Temperature.java")]+glob.glob(f"{tests_dir}/*.java")
    c=subprocess.run(["javac","-nowarn","-cp",SHIM,"-d",out]+srcs,capture_output=True,text=True)
    if c.returncode: return {"compile_error":c.stderr[-2000:]}
    ids=[]
    for f in glob.glob(f"{tests_dir}/*.java"):
        cls=os.path.basename(f)[:-5]
        ids+= [f"{cls}#{m}" for m in re.findall(r"@Test\s+void (\w+)\(",open(f).read())]
    r=subprocess.run(["java","-cp",f"{SHIM}{SEP}{out}","Runner2"]+sorted(ids),capture_output=True,text=True,timeout=120)
    res={}
    for l in r.stdout.splitlines():
        p=l.split("\t")
        if p[0] in("PASS","FAIL"): res[p[1]]={"ok":p[0]=="PASS","msg":p[2] if len(p)>2 else ""}
    return res
def metrics(impl):
    t=open(impl).read(); t2=re.sub(r"/\*.*?\*/","",t,flags=re.S); t2=re.sub(r"//[^\n]*","",t2)
    t2=re.sub(r'"(?:\\.|[^"\\])*"','""',t2)
    loc=sum(1 for l in t2.splitlines() if l.strip() and l.strip() not in("{","}"))
    meth={}
    for m in re.finditer(r"(public|private)\s+static\s+[\w\[\]<>]+\s+(\w+)\s*\([^)]*\)\s*\{",t2):
        i=m.end(); d=1; j=i
        while d: j+=1; d+= t2[j-1]=="{"; d-= t2[j-1]=="}"
        body=t2[i:j]
        cc=1+len(re.findall(r"\b(if|for|while|case|catch)\b|&&|\|\||\?",body))
        meth[m.group(2)]=cc
    return {"loc":loc,"methods":len(meth),"cc_total":sum(meth.values()),"cc_max":max(meth.values()),"cc_per_method":meth}
impl=sys.argv[1]; tag=sys.argv[2]; ensure_shim()
v=SUITES["visible"]; shutil.rmtree(v,ignore_errors=True); os.makedirs(v)
for f in glob.glob(os.path.join(ROOT,"src","test","java","visible","*.java"))+[os.path.join(ROOT,"src","test","java","TemperatureConverterTest.java")]: shutil.copy(f,v)
out={k:run(impl,d,tag+k) for k,d in SUITES.items()}; out["metrics"]=metrics(impl)
os.makedirs(os.path.join(ROOT,"results","scores"),exist_ok=True)
json.dump(out,open(os.path.join(ROOT,"results","scores",tag+".json"),"w"),indent=1)
for k in("visible","hidden_raw","hidden_corrected","spec"):
    v=out[k]; 
    if "compile_error" in v: print(tag,k,"COMPILE ERROR"); continue
    print(tag,k,sum(x["ok"] for x in v.values()),"/",len(v))
print(tag,{k:v for k,v in out["metrics"].items() if k!="cc_per_method"})
