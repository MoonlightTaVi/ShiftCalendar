A job shift calculator and calendar.

Stack:
* Java 17 (Maven)
* JavaFX
* Lombok, JUnit Jupiter

# Features

Check whether you (or anyone else) will be working (was working)
on a specific day (whether in the future or in the past),
based on the job shift specifics.

For example: for a usual 5/2 working week that starts at Monday (any Monday),
all the days from Monday and until Friday are considered working days,
and the weekends are day-offs.

* The numbers of consequtive woking days and days-off are customizable.
* The start date (any working day that immediately follows the consequtive days-off) can be set to any day.
* It is possible to check both the future and the past dates.
* Both CLI and GUI (JavaFX) are fully functional.
* The user preferences are saved to a TXT file before each application shutdown.

# Builds

The application is available in a couple of versions:
- CLI build (< 10 Mb)
- GUI build (> 200 Mb)

The CLI version works on any OS as long as JDK 17+ is installed: run
`java -jar <app-name>` in the bash (in the application directory) to launch. It is also shipped with `.sh` and `.bat` scripts
which will launch the application when double-clicked.

The GUI version is completely standalone 
(it includes JDK 17 in it, therefore it takes that much space) and is only
available for Linux at the current moment.

To launch the GUI version, double click the image file from the `bin` directory;
a shortcut to this image can also be created manually.