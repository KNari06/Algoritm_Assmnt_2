# Assignment 2 – Insertion Sort Implementation

## Overview
This project implements **Insertion Sort** with optimizations for nearly-sorted arrays.  
Metrics are collected for comparisons and assignments.

## Project Structure
- `algorithms/InsertionSort.java` — main algorithm
- `metrics/PerformanceTracker.java` — metrics collection
- `cli/BenchmarkRunner.java` — benchmark runner
- `src/test/java/algorithms/InsertionSortTest.java` — JUnit tests
- `docs/analysis-report.pdf` — final report (to be added)

## Run Benchmark
```bash
javac -d out src/main/java/**/*.java
java -cp out cli.BenchmarkRunner
