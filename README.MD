# Session Timer

A simple menu-driven stopwatch that logs your focus sessions.

## Requirements
- Java 25 (or compatible JDK/JRE)

## How to compile 
```cmd
javac -d bin sessiontimer\*.java
```
## How to run
```cmd
java -cp bin sessiontimer.Session
```

## Usage
When you start the program, the following menu will appear:

```
1. Start new timer
2. Check prior timers
3. Quit
```
* Press 1 to start a new timer
* Press 2 to view previously logged sessions
* Press 3 to quit

Each completed timer session is automatically saved to log.txt.