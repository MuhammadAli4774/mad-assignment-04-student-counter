# Student Counter

Mobile Application Development (CS02310), Assignment 04.

The app saves each student's name and section to Cloud Firestore. A Save Student
button validates the form. View Students opens a second screen with the student
ID, name and section. The list is sorted by the numeric sequence.

## Tools

Android Studio, Java 17, XML, Android SDK 36, Gradle and Cloud Firestore.

## Hosted Firebase setup

1. Open the StudentCounter folder in Android Studio and use JDK 17 for Gradle.
2. In Firebase Console, create a project and register an Android app with the
   package name `edu.uol.studentcounter`.
3. Download your project's `google-services.json` and place it in `app/`.
   Keep it local. It is excluded by `.gitignore`.
4. Enable Cloud Firestore in Native mode. For a classroom demo, you can use a
   fresh test-mode database with sample data. Test mode is temporary and
   unsuitable for production. The `students` collection and counter document
   appear automatically after the first successful save.
5. Sync Gradle and run the app on a phone or emulator with internet access.
   From a terminal, use `./gradlew assembleDebug` on macOS/Linux or
   `gradlew.bat assembleDebug` on Windows.

## How the counter works

The app reads `counters/students.nextNumber` in a Firestore transaction. A new
database starts at 1. It creates a document such as `students/Student-01` and
writes the next counter value in that same transaction. If the transaction
fails, neither write is committed. Restarting the app leaves the stored counter
available. Keep the counter document together with the student records when
repeating demonstrations.

Each record contains `name`, `section`, and `sequence`. The numeric field
keeps the list in order beyond Student-99.

## Run with the Local Emulator Suite

Start the Firestore emulator from the project folder.

`firebase emulators:start --only firestore --project demo-student-counter`

Start an Android Studio emulator in Device Manager. Build and install the
local demo from this folder. Use `gradlew.bat` instead of `./gradlew` on Windows.

`./gradlew -PstudentCounterEmulator=true installDebug`

The demo connects to the Firestore emulator on the host machine at
`10.0.2.2:8080`. Open `http://localhost:4000/firestore` to inspect the records.
Restarting the Android app leaves the emulator database running. Stops or
resets of the database emulator itself can clear its data.

## Demo results

All four checks passed on an Android API 28 emulator with Firebase Local
Emulator Suite. Three saves created Student-01 through Student-03. After an
app force-stop and relaunch, the next save created Student-04. The app then
displayed all four records and blocked a save with both fields blank.

| Input and records | Restart and validation |
| --- | --- |
| [Student input](docs/screenshots/input-screen.png) | [Student-04 after restart](docs/screenshots/restart-student-04.png) |
| [Saved students](docs/screenshots/saved-students.png) | [Blank input validation](docs/screenshots/blank-validation.png) |

[Firestore emulator record data](docs/firestore-emulator-records.json)
