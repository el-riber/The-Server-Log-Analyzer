# Server Log Analyzer

This program analyzes a messy server log file and produces three outputs:

## Level 1: errors.txt
Extracts all lines that contain `[ERROR]`.

## Level 2: report.txt
Parses the log and counts how many INFO, WARN, and ERROR messages appear.
Includes a total message count.

## Level 3: clean.log
Creates a simplified log where timestamps are removed, leaving only:
[LEVEL] message

## How to Run
1. Place `server.log` in the same folder as LogAnalyzer.java.
2. Compile:
   javac LogAnalyzer.java
3. Run:
   java LogAnalyzer

This will generate:
- errors.txt  
- report.txt  
- clean.log  
