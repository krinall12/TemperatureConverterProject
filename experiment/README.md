# Experiment: incremental TDD vs bulk requirements for AI code generation

This folder holds everything needed to repeat and check the experiment reported in the COMP 3520 research paper.

## Research question

Does giving an AI coding assistant one failing test at a time (incremental TDD) produce more correct Java code than giving it all requirements at once (bulk)?

## Design

| | Bulk (one-shot) | Incremental TDD |
|---|---|---|
| Specification | Full `docs/FEATURES.md` up front | Only the section for the feature of the test just revealed |
| Visible tests | All 42 at once | Revealed one at a time (39, plus 3 baseline tests visible from the start) |
| Instruction | Write the whole implementation in one write, then run tests | Red-green-refactor: minimal change per test, do not code ahead |
| Test-run budget | At most 5 runs in total | At most 5 runs per revealed test |
| Runs | 3 independent sessions | 3 independent sessions |

- **AI coder:** Claude Opus 5.5, used as fresh, independent agent sessions with no shared context. Each session saw only its own sandbox.
- **Starting state** (`starting-state/`): the three original converter methods from Assignment 3 plus stubs that throw `UnsupportedOperationException` for features 1 to 12.
- **Hidden tests** (`../hidden-tests/`, 55 tests): never shown to any session. They were used only after all sessions had finished.
- **Corrected hidden tests** (`evaluation/hidden-tests-corrected/`): two hidden tests have wrong expected values, and the reference solution fails them too. `convertAndRound(25.0,"C","C",0)` should be 25.0, not 0.0. `fahrenheitToKelvin(-350.0)` should be 60.9278, not 53.15. Results are reported for both the raw and the corrected suite.
- **Spec-example tests** (`evaluation/spec-example-tests/`, 41 tests): every worked example in `FEATURES.md`, turned into one test each. This gives a third check, independent of the hidden tests.

## Folder layout

```
experiment/
  starting-state/   stubs + FEATURES.md given to every session
  prompts/          exact prompts given to the AI sessions
  harness/          ./tdd driver (harness.py), single-test runner, test order, JUnit subset
  runs/<run>/       final code, automatic cycle log, condensed session report
  evaluation/       score.py, aggregate.py, corrected hidden tests, spec-example tests
  new_run.sh        create a fresh sandbox for a new session
  score_all.sh      re-score every run and rebuild results/
../results/         summary.csv, cycle_log.csv (all runs), usage.csv, scores/*.json
```

## Reproduce the scores (about 1 minute)

Needs Java 21+ and Python 3. No Maven download is required.

```bash
bash experiment/score_all.sh
```

This compiles each final implementation against the visible, hidden, corrected hidden and spec-example suites. It writes `results/scores/<run>.json`, `results/summary.csv` and `results/cycle_log.csv`.

The harness uses a small JUnit-compatible runner (`harness/junit-shim`, `harness/Runner2.java`). It implements only the parts of the JUnit 5 API the tests use: `@Test`, `assertEquals` with a delta, `assertThrows` and `assertArrayEquals`. It was used because the machine that ran the experiment could not download from Maven Central, and it reports each test separately. To cross-check one run with real JUnit 5 through Maven, copy `runs/<run>/TemperatureConverter.java` over `src/main/java/TemperatureConverter.java`, copy `hidden-tests/*.java` into `src/test/java/`, run `mvn test`, then restore the files.

## Repeat the experiment with a new session

```bash
bash experiment/new_run.sh incremental incremental_4     # or: bulk bulk_4
```

Give an AI assistant the prompt in `prompts/<condition>.txt`, with `<SANDBOX>` replaced by the sandbox path. When it finishes, copy the sandbox's `src/TemperatureConverter.java` and `cycle_log.csv` into `runs/<name>/`, add a line to `results/usage.csv`, and run `score_all.sh`.

## Cycle log columns (written automatically by `./tdd run`)

`timestamp, condition, feature, test, attempt, tests_passed, tests_failed, regression_failures, compiled, notes`

`regression_failures` counts tests that passed on the previous run and fail now.

## Excluded earlier attempt

The earlier commit "Condition A: one-shot implementation" (`1867b1c`, on `main`) is identical to `reference-solution/TemperatureConverter.java` except for the header comment. It therefore cannot count as an independent AI result and is excluded from the analysis. The "Experiment starting state" commits (`b2602fe`, `167a6f9`) already contained full implementations rather than stubs, so `starting-state/` was rebuilt from the Assignment 3 version (`3360260`) plus stubs.
