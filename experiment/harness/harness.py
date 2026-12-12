#!/usr/bin/env python3
"""Experiment harness: compiles the run's TemperatureConverter.java and runs tests; logs every cycle."""
import os, sys, subprocess, re, csv, json, time, shutil, glob
H = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, H)
from common import ROOT, SHIM, SEP, ensure_shim
VIS = os.path.join(ROOT, "src", "test", "java")   # visible tests + 3 baseline tests
ORDER = [l.split() for l in open(f"{H}/order.txt") if l.strip()]  # feature class method
BASE = [("0","TemperatureConverterTest",m) for m in ["celsiusToFahrenheit_zeroCelsius_returns32","fahrenheitToCelsius_212Fahrenheit_returns100","celsiusToKelvin_zeroCelsius_returns273point15"]]

def run_dir(): return os.environ.get("RUN_DIR") or os.getcwd()
def state_path(rd): return os.path.join(H, "state", os.path.basename(rd)+".json")
def load(rd):
    p=state_path(rd)
    return json.load(open(p)) if os.path.exists(p) else {"revealed":0,"attempt":0,"last_pass":[],"runs":0}
def save(rd,s): os.makedirs(os.path.join(H,"state"),exist_ok=True); json.dump(s,open(state_path(rd),"w"))

def compile_and_run(rd, tests):
    ensure_shim(); out=os.path.join(H,".build","run_"+os.path.basename(rd)); shutil.rmtree(out,ignore_errors=True); os.makedirs(out)
    srcs=[f"{rd}/src/TemperatureConverter.java",f"{rd}/src/Temperature.java"]+glob.glob(f"{VIS}/visible/*.java")+[f"{VIS}/TemperatureConverterTest.java"]
    c=subprocess.run(["javac","-nowarn","-cp",SHIM,"-d",out]+srcs,capture_output=True,text=True)
    if c.returncode!=0:
        err="\n".join(l for l in c.stderr.splitlines() if "Picked up" not in l)
        return None, err
    r=subprocess.run(["java","-cp",f"{SHIM}{SEP}{out}","Runner2"]+[f"{t[1]}#{t[2]}" for t in tests],capture_output=True,text=True,timeout=60)
    res={}
    for l in r.stdout.splitlines():
        p=l.split("\t"); 
        if p[0] in("PASS","FAIL"): res[p[1]]=(p[0], p[2] if len(p)>2 else "")
    return res, None

def log(rd,row):
    f=f"{rd}/cycle_log.csv"; new=not os.path.exists(f)
    with open(f,"a",newline="") as fh:
        w=csv.writer(fh)
        if new: w.writerow(["timestamp","condition","feature","test","attempt","tests_passed","tests_failed","regression_failures","compiled","notes"])
        w.writerow(row)

def src(cls,m):
    t=open(f"{VIS}/visible/{cls}.java").read()
    i=t.index(f"void {m}("); j=t.rfind("@Test",0,i); depth=0; k=t.index("{",i)
    for n in range(k,len(t)):
        depth+= t[n]=="{"; depth-= t[n]=="}"
        if depth==0: return t[j:n+1]

def cmd_run(rd,cond):
    s=load(rd); s["runs"]+=1
    if cond=="bulk": tests=BASE+[tuple(o) for o in ORDER]; feat="all"; test="all"
    else:
        tests=BASE+[tuple(o) for o in ORDER[:s["revealed"]]]
        cur=ORDER[s["revealed"]-1] if s["revealed"] else ("0","-","baseline"); feat=cur[0]; test=cur[2]
    s["attempt"]+=1
    res,err=compile_and_run(rd,tests)
    ts=time.strftime("%Y-%m-%dT%H:%M:%S")
    if res is None:
        log(rd,[ts,cond,feat,test,s["attempt"],0,len(tests),"",False,"compile error"]); save(rd,s)
        print("COMPILATION FAILED:\n"+err[:3000]); return
    passed=[k for k,v in res.items() if v[0]=="PASS"]; failed=[k for k,v in res.items() if v[0]=="FAIL"]
    reg=[k for k in s["last_pass"] if k in failed]
    log(rd,[ts,cond,feat,test,s["attempt"],len(passed),len(failed),len(reg),True,";".join(x.split('#')[1] for x in reg)])
    s["last_pass"]=passed; save(rd,s)
    print(f"Tests run: {len(tests)}  passed: {len(passed)}  failed: {len(failed)}  regressions: {len(reg)}")
    for k in failed: print(f"  FAIL {k}: {res[k][1]}")
    if cond=="incremental" and not failed: print("All revealed tests pass. You may run: ./tdd next")

def cmd_next(rd):
    s=load(rd)
    if s["revealed"]>=len(ORDER): print("No more tests. The experiment is complete."); return
    if s["revealed"]>0 and len(s["last_pass"])<len(BASE)+s["revealed"]:
        print("Not allowed: the current test and all earlier tests must pass first (run ./tdd run)."); return
    o=ORDER[s["revealed"]]; s["revealed"]+=1; s["attempt"]=0; save(rd,s)
    print(f"Test {s['revealed']} of {len(ORDER)}  (Feature {o[0]}, class {o[1]})\nconstant used in test classes: private static final double DELTA = 0.0001;\n")
    print(src(o[1],o[2]))

if __name__=="__main__":
    cond=sys.argv[1]; c=sys.argv[2]; rd=run_dir()
    if c=="run": cmd_run(rd,cond)
    elif c=="next" and cond=="incremental": cmd_next(rd)
    else: print("unknown command")
