Build this:
A command-line tool in Java called session (or grind) that does one job well:

session start [minutes] — starts a timed focus block and records it when it ends (or when you run session stop).
session log — shows today’s total focused minutes and a short list of sessions.
session week — shows the last 7 days with daily totals and a simple streak count (days with at least 45 focused minutes).

Store the data in a plain text file or a tiny SQLite database in the user’s home directory. No GUI, no web, no accounts, no extra features.
Why this exact project

It is small enough that you can finish a working version in a few focused days.
It directly attacks the real problem you described (media vs creation and sticking to a plan).
You will use it every day, which creates the feedback loop that makes practice feel less like homework.
It produces a clean, finished artifact you can put on GitHub and talk about in interviews.
It forces the exact skills that matter at your stage: argument parsing, file I/O, simple state, clear output, and shipping something that actually runs.