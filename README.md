# PrimeAnalyzer

Chương trình Java đơn giản kiểm tra số nguyên tố, minh họa **vòng lặp** (`for`)
và **lệnh rẽ nhánh** (`if`) trong cùng một phương thức.

## Cấu trúc

```
prime-analyzer/
├── src/main/java/PrimeAnalyzer.java                     # chương trình chính
├── src/test/java/PrimeAnalyzerStatementCoverageTest.java # Issue #1: statement coverage
├── src/test/java/PrimeAnalyzerPathCoverageTest.java      # Issue #2: path coverage
└── lib/                                                  # các jar JUnit 5 cần thiết
```

## Chạy chương trình

```bash
javac -d target/classes src/main/java/PrimeAnalyzer.java
java -cp target/classes PrimeAnalyzer
```

## Chạy test

```bash
javac -d target/classes src/main/java/PrimeAnalyzer.java
javac -cp "target/classes:lib/*" -d target/test-classes src/test/java/*.java
java -jar lib/junit-platform-console-standalone-1.9.1.jar \
  -cp target/classes:target/test-classes \
  --scan-classpath target/test-classes \
  --details=tree
```

Kết quả mong đợi: **17/17 test pass** (6 test statement coverage, 11 test path coverage).

## Notes

- Path coverage tests are present in `src/test/java/PrimeAnalyzerPathCoverageTest.java`.
  These tests exercise independent control-flow paths through `isPrime(int)` and
  array cases in `countPrimes(int[])`.
