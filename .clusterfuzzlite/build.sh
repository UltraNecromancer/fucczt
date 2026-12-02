#!/bin/bash -eu
# 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
export PYTHONPATH="$SRC/pqproof"
for fuzzer in "$SRC"/pqproof/tests/fuzz/*_fuzzer.py; do
  compile_python_fuzzer "$fuzzer"
done
