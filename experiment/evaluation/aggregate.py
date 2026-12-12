#!/usr/bin/env python3
"""Aggregate cycle logs + scores into results/summary.csv and print a table."""
import csv, json, os, statistics as st
ROOT=os.path.abspath(os.path.join(os.path.dirname(os.path.abspath(__file__)),"..",".."))
R=os.path.join(ROOT,"experiment","runs"); RES=os.path.join(ROOT,"results")
usage={r["run"]:r for r in csv.DictReader(open(f"{RES}/usage.csv"))}
rows=[]
for run in sorted(os.listdir(R)):
    cond="bulk" if run.startswith("bulk") else "incremental"
    log=list(csv.DictReader(open(f"{R}/{run}/cycle_log.csv")))
    s=json.load(open(f"{RES}/scores/{run}.json"))
    cnt=lambda k:(sum(v["ok"] for v in s[k].values()),len(s[k]))
    runs=len(log); reg=sum(int(r["regression_failures"] or 0) for r in log)
    comp_fail=sum(r["compiled"]=="False" for r in log)
    if cond=="incremental":
        per={}
        for r in log:
            if r["test"]=="baseline": continue
            per.setdefault(r["test"],[]).append(r)
        red=sum(1 for t,v in per.items() if int(v[0]["tests_failed"])>0)
        already=sum(1 for t,v in per.items() if int(v[0]["tests_failed"])==0)
        repairs=sum(max(0,len(v)-2) for t,v in per.items() if int(v[0]["tests_failed"])>0)
        extra=f"red={red};already_green={already};extra_repair_runs={repairs}"
    else: extra=f"initial_pass={log[0]['tests_passed']}/{int(log[0]['tests_passed'])+int(log[0]['tests_failed'])}"
    m=s["metrics"]; u=usage.get(run,{})
    rows.append(dict(run=run,condition=cond,test_runs=runs,compile_failures=comp_fail,regressions=reg,
        visible=f"{cnt('visible')[0]}/{cnt('visible')[1]}",hidden_raw=f"{cnt('hidden_raw')[0]}/{cnt('hidden_raw')[1]}",
        hidden_corrected=f"{cnt('hidden_corrected')[0]}/{cnt('hidden_corrected')[1]}",spec=f"{cnt('spec')[0]}/{cnt('spec')[1]}",
        loc=m["loc"],methods=m["methods"],cc_total=m["cc_total"],cc_max=m["cc_max"],
        tokens=u.get("subagent_tokens",""),tool_uses=u.get("tool_uses",""),duration_s=u.get("duration_s",""),notes=extra))
w=csv.DictWriter(open(f"{RES}/summary.csv","w",newline=""),fieldnames=rows[0].keys()); w.writeheader(); w.writerows(rows)
for r in rows: print(r)
# combined cycle log for all runs (results/cycle_log.csv)
with open(f"{RES}/cycle_log.csv","w",newline="") as fh:
    out=None
    for run in sorted(os.listdir(R)):
        for r in csv.DictReader(open(f"{R}/{run}/cycle_log.csv")):
            if out is None: out=csv.DictWriter(fh,fieldnames=["run"]+list(r.keys())); out.writeheader()
            out.writerow({"run":run,**r})
