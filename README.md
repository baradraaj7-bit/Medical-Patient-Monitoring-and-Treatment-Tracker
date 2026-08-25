# Medical Patient Monitoring and Treatment Tracker

A desktop JavaFX application for tracking patients, their symptoms, medications, treatments, and conditions. Built as a project for a Data Structures course, with the core storage engine implemented from scratch using a custom **doubly linked list** (no built-in Java collections used for the main data model).

## Features

- **Patient management** — add, view, and search patient records
- **Symptom tracking** — log symptoms per patient with dates
- **Medication tracking** — record dosage and frequency per patient
- **Treatment tracking** — track treatment start/end dates
- **Condition lookup** — map medical conditions to their typical treatments and medications

## Data Structures

The project's core data model is a **custom generic doubly linked list** (`DoublyLinkList<T>`), implemented manually with:
- `addFirst` / `addLast` / `add(index, data)`
- `removeFirst` / `removeLast` / `remove(index)` / `remove(data)`
- Full forward/backward traversal via `Node<T>` (`next` / `prev` pointers)

Each entity (patients, symptoms, medications, treatments, conditions) is stored and managed using this list rather than Java's built-in `LinkedList` or `ArrayList`, as the goal of the project was to practice implementing and using a linked data structure directly.

## Tech Stack

- **Java** (JavaFX for the UI)
- **JavaFX Controls / FXML / Base / Graphics** modules
- Plain text files as a lightweight persistence layer (see below)

## Project Structure

```
proj2/
├── src/application/
│   ├── Main.java              # App entry point, builds the main menu UI
│   ├── DoublyLinkList.java    # Custom doubly linked list + Node class
│   ├── ParentList.java        # Patient list logic
│   ├── PatientMenu.java       # Patient UI screen
│   ├── SymptomList.java / SymptomMenu.java
│   ├── MedicationsList.java / MedicationsMenu.java / Medications.java
│   ├── TreatmentsList.java / TreatmentsMenu.java / Treatments.java
│   ├── conditionsList.java / CanditionMenu.java / conditions.java
│   ├── patients.java
│   └── application.css        # UI styling
├── patients.txt
├── symptoms.txt
├── medications.txt
├── treatments.txt
└── conditions.txt
```

## Data Files

The app reads/writes plain `.txt` files as a simple persistence layer (comma-separated records), for example:

```
patients.txt      -> id,name,age,condition
medications.txt   -> medId,patientId,name,dosage,frequency
symptoms.txt      -> symptom,date
treatments.txt    -> treatmentId,patientId,name,startDate,endDate
conditions.txt    -> condition|treatments|medications
```

This is sample/demo data for the course project, not real patient information.

## Running the Project

This is a JavaFX project (built originally with Eclipse + e(fx)clipse). To run it locally:

1. Make sure you have a **JDK 17+** and the **JavaFX SDK** installed.
2. Import the project into Eclipse (or your IDE of choice) as an existing Java project.
3. Add the JavaFX SDK `lib` folder to your module path.
4. Run `Main.java` with the VM arguments:
   ```
   --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
   ```

## Notes

- This project was built while learning data structures, so the emphasis is on the custom `DoublyLinkList` implementation rather than production-grade software architecture (e.g. file I/O is not exception-safe, and there's no database layer).
- Sample data in the `.txt` files is fictional and used only to demo the app.

## License

This project is shared for educational/portfolio purposes.
