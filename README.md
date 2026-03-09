## Student Registration Android App

This is a simple Android application that demonstrates how to build a **student registration form** backed by a local **SQLite** database.

The main screen allows a user to:
- Enter a student's **full name**, **student ID**, and **email address**
- Select a **department** from a drop‑down list (Computer Science, Engineering, Business, Arts)
- Choose a **gender** via radio buttons
- Tap **Register** to save the record to the local database
- Tap **View All** to see all saved students in a dialog

Internally, the app uses:
- `MainActivity` for the UI and form logic
- `StudentDBHelper` (a `SQLiteOpenHelper` subclass) to create and manage the `students` table

### Project Structure

- `app/src/main/java/com/example/a1690489968/MainActivity.java`  
  Handles user input, validation, and button actions (`Register` and `View All`).
- `app/src/main/java/com/example/a1690489968/StudentDBHelper.java`  
  Defines the `students` table and provides an `insertStudent(...)` method to store records.
- `app/src/main/res/layout/activity_main.xml`  
  Defines the registration form layout (text fields, spinner, radio buttons, and buttons).
- `app/src/main/AndroidManifest.xml`  
  Declares `MainActivity` as the launcher activity.

### Requirements

- Android Studio (Arctic Fox or newer is recommended)
- Android Gradle Plugin compatible with the existing `build.gradle.kts` files
- Minimum Android SDK / target SDK are managed in the Gradle and `AndroidManifest` configuration

### How to Build and Run

1. **Clone or open** this project in Android Studio.
2. Let Android Studio **sync Gradle** and download any required dependencies.
3. Connect an Android device or start an emulator.
4. Click **Run** ▶ in Android Studio and select your device/emulator.

Once the app launches:

1. Fill in the **Full Name**, **Student ID**, and **Email** fields.
2. Select a **Department** from the spinner.
3. Choose a **Gender**.
4. Tap **Register** to save the student.
5. Tap **View All** to display all stored students in an alert dialog.

### Notes

- Email addresses are validated using Android's built‑in email pattern; invalid emails will not be accepted.
- If required, you can extend `StudentDBHelper` with update/delete methods or additional columns to fit more complex use cases.

