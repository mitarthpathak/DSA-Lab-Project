# College Placement Management System

A simple console-based Java project to manage student placement records.
Built for the DSA Lab project.

**Name:** Mitarth Pathak
**Roll No:** 25EACCS190
**Language:** Java (console only, no GUI)

## DSA Concepts Used

| Concept | Where it is used |
|---------|------------------|
| Array | Stores all student records (`Student[]`) |
| Sorting | Bubble Sort to sort students by CGPA (high to low) |
| Searching | Linear Search to find a student by name |
| BST | Stores students by ID for fast search and sorted display (inorder) |

## Features

1. Add a student (ID, name, CGPA)
2. Display all students
3. Sort students by CGPA (Bubble Sort)
4. Search student by name (Linear Search)
5. Search student by ID (BST)
6. Mark a student as placed (company name)
7. Show all placed students
8. Show students sorted by ID (BST inorder traversal)

## Time Complexity

- Bubble Sort: O(n²)
- Linear Search: O(n)
- BST Insert / Search: O(log n) average, O(n) worst case
- BST Inorder Traversal: O(n)

## How to Run

```bash
javac Main.java
java Main
```

## Sample Menu

```
--- College Placement Management System ---
1. Add Student
2. Display All Students
3. Sort by CGPA (Bubble Sort)
4. Search by Name (Linear Search)
5. Search by ID (BST)
6. Place a Student
7. Show Placed Students
8. Show Students sorted by ID (BST Inorder)
0. Exit
```

## Notes

- Maximum 100 students (fixed-size array).
- Duplicate student IDs are not allowed.