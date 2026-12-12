"""Shared paths and helpers. Everything is relative to the repository root."""
import os, subprocess, glob
HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.abspath(os.path.join(HERE, "..", ".."))
BUILD = os.path.join(HERE, ".build")
SHIM = os.path.join(BUILD, "shim")
SEP = ";" if os.name == "nt" else ":"
def ensure_shim():
    """Compile the minimal JUnit-compatible runner (subset of the JUnit 5 API used by the tests)."""
    if os.path.exists(os.path.join(SHIM, "Runner2.class")): return
    os.makedirs(SHIM, exist_ok=True)
    srcs = glob.glob(os.path.join(HERE, "junit-shim", "**", "*.java"), recursive=True) + [os.path.join(HERE, "Runner2.java")]
    subprocess.run(["javac", "-nowarn", "-d", SHIM] + srcs, check=True, capture_output=True)
