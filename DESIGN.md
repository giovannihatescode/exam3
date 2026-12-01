# Hospital Emergency Room Triage System

## 1. Project Overview
A hospital emergency room system that prioritizes patients based on medical severity.
## 2. Problem Statement
Patients with critical injuries should receive treatment before patients with minor injuries.
## 3. Functional Requirements
Register, prioritize, search, remove, and treat patients.
## 4. Data Structures
PriorityQueue for patient priority, HashMap for patient searches, and ArrayList for treatment history
## 5. UML Class Diagram
Three classes: Patient, TriageQueue, and Main, including their variables and methods.
## 6. Time Complexity Analysis
Insertion: O(log n), removal: O(log n), viewing the highest-priority patient: O(1).
## 7. Testing Plan
Test different severity levels, equal priorities, and an empty queue.