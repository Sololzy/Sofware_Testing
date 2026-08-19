---
title: "Write JUnit tests (path coverage)"
---

Write JUnit tests to achieve path coverage for `PrimeAnalyzer`.

Requirements:
- Cover independent control-flow paths through `isPrime(int)` (e.g., n<2, n==2, even >2, odd composites found early/late, odd primes where loop runs fully).
- Cover array cases for `countPrimes(int[])` (empty array, all-prime, all-composite, mixed).
- Use JUnit 5 and place tests under `src/test/java`.

Suggested tests already present in `src/test/java/PrimeAnalyzerPathCoverageTest.java`.

Please create/verify tests and commit with message: "Add path-coverage tests for PrimeAnalyzer".
