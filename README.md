# Personal Task Manager

## App Description
A simple, offline Android application designed to help users create, view, manage, and delete personal tasks and notes. Built with Kotlin and modern Android architecture.

## Screenshots

[Main Screen](screenshot1.png)
[Add Task Screen](screenshot2.png)

## Brief Explanation of Design Choices
* **Architecture:** Implemented the recommended Android architecture (UI Layer -> ViewModel -> Data Layer) to keep the code clean and scalable.
* **Data Persistence:** Chose **Room Database** instead of SharedPreferences. Room provides a robust abstraction layer over SQLite, making it much safer and easier to store complex lists of Task objects.
* **State Management:** Utilized **ViewModel** and `LiveData` to ensure the UI state (like typed text or the loaded list) survives configuration changes like screen rotations.
* **UI Design:** Used Material Design components (CardView, FloatingActionButton) and extracted all hardcoded strings and colors to resource files for better accessibility and localization.