# 🩺 Physician Assistant (AIDoutor)

### AED Practical Assignment 2024/25  
**Course:** Algorithms and Data Structures  
**IDE:** NetBeans (JDK 1.7 or later)  
**Language:** Java  

---

## 📘 Project Overview

This project implements an **AI-based diagnostic assistant** named `AIDoutor`.  
The system helps doctors diagnose illnesses based on patients' reported symptoms.  
It uses a **dictionary of illnesses and symptoms** stored in a text file and suggests possible illnesses that match a patient’s symptoms.

---

## ⚙️ Features

- **Load Illness Dictionary:**  
  Reads a file (`Data_EN.txt`) containing illnesses and their associated symptoms.
  
- **Add Patient Symptom:**  
  Adds a symptom to the current patient's symptom list and returns illnesses associated with those symptoms.
  
- **Remove Symptom:**  
  Removes a specified symptom from the patient's symptom list.
  
- **Clear Patient Data:**  
  Clears all current symptoms for a patient.
  
- **Matching Report:**  
  Displays a list of illnesses related to the patient’s current symptoms, showing:
  - Number of matching symptoms per illness.
  - Illnesses with 2 or more matching symptoms are **highlighted**.

---

## 🧩 Class Structure

### `AIDoutor.java`

**Main Responsibilities:**
- Store and manage illness–symptom relationships.
- Maintain the current patient’s symptom list.
- Compute and display possible illnesses based on symptom matching.

**Key Methods:**

| Method | Description |
|--------|--------------|
| `readData(String filename)` | Reads illness–symptom data from `Data_EN.txt` into an internal dictionary. |
| `addSymptom(String symptom)` | Adds a symptom to the current patient and returns the matching illnesses. |
| `removeSymptom(String symptom)` | Removes a symptom from the patient's symptom list. |
| `clearPatient()` | Clears all patient symptoms. |
| `getPossibleIllnesses()` | Returns illnesses and the number of matching symptoms. |

**Note:**  
If a method is not implemented, it must include the line:  
```java
throw new UnsupportedOperationException("Method not implemented!");
