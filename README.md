# Student Counter

Mobile Application Development (CS02310), Assignment 04.

The app saves each student's name and section to Cloud Firestore. A Save Student
button validates the form. View Students opens a second screen with the student
ID, name and section. The list is sorted by the numeric sequence.

## Tools

Android Studio, Java 17, XML, Android SDK 35, Gradle and Cloud Firestore.

## Setup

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

## Demo and screenshots

On a fresh demo database, save three sample students. Capture the input screen
and the Firestore collection, with `name` and `section` visible for each of
Student-01 through Student-03. Close and reopen the app, save a fourth sample,
and capture both the Student-04 confirmation and the Saved Students screen.
Finally try a blank name or section and record the message.

Place the running app's screenshots in `docs/screenshots/` and add them to
this section before submitting the repository. Use sample student names.
