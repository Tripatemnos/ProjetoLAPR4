REM set the class path,
REM assumes the build was executed with maven copy-dependencies
SET BASE_CP=shodrone.app.other.console\target\shodrone.app.other.console-1.4.0-SNAPSHOT.jar;shodrone.app.other.console\target\dependency\*;

REM call the java VM, e.g, 
java -cp %BASE_CP% eapli.shodrone.app.other.console.OtherApp
