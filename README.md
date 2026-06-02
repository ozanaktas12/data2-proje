# 🎓 Campus Lost & Found Item Tracker

A GUI-based Java application for managing lost and found items on a university campus.  
Built as a **Data Structures course project** using custom **LinkedList** and **Binary Search Tree (BST)** implementations.

---

## 📌 Project Overview

Students and staff can:
- **Report** a lost or found item with details (name, category, location, description)
- **View** all reported items in a sortable table
- **Search** items by category (using BST) or by keyword (using LinkedList traversal)
- **Update** the status of an item: `Lost → Found → Returned to Owner`
- **Delete** an item from the system

---

## 🏗️ Data Structures Used

| Structure | Where | Purpose |
|-----------|-------|---------|
| **Custom LinkedList** | `ItemLinkedList.java` | Stores all item records sequentially. Used for add, remove, search-by-name, and status update. |
| **Binary Search Tree (BST)** | `CategoryTree.java` | Organizes items by category alphabetically. Enables fast category-based search in O(log n). |

Every item added to the system is stored in **both** structures simultaneously:
- The LinkedList keeps a flat list of all items
- The BST groups them by category for efficient category searches

---

## 🛠️ Tech Stack

- **Language:** Java 11+
- **GUI:** Java Swing (built-in, no external libraries)
- **Build:** No Maven/Gradle needed — pure Java

---

## 🚀 How to Run

### Option 1 — Eclipse (Recommended)

1. Open Eclipse
2. **File → New → Java Project**
3. Uncheck **"Use default location"**
4. Browse and select this project folder
5. Click **Finish**
6. Right-click `Main.java` → **Run As → Java Application**

### Option 2 — VS Code

1. Install [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
2. Open the project folder in VS Code
3. Open `src/com/campuslostfound/Main.java`
4. Click the ▶ **Run** button at the top right

### Option 3 — Terminal (macOS/Linux)

```bash
# Compile
find src -name "*.java" | xargs javac -d out

# Run
java -cp out com.campuslostfound.Main
```

> **Requirement:** Java 11 or higher must be installed.  
> Check with: `java -version`

---

## 📁 Project Structure

```
src/
└── com/campuslostfound/
    ├── Main.java                         # Entry point
    │
    ├── model/
    │   ├── Item.java                     # Item entity (id, name, category, status...)
    │   ├── ItemStatus.java               # Enum: LOST | FOUND | RETURNED
    │   └── ItemType.java                 # Enum: LOST | FOUND
    │
    ├── datastructures/
    │   ├── linkedlist/
    │   │   ├── ItemNode.java             # Node class for the linked list
    │   │   └── ItemLinkedList.java       # Custom singly linked list
    │   └── tree/
    │       ├── CategoryTreeNode.java     # Node class for the BST
    │       └── CategoryTree.java         # Binary Search Tree by category name
    │
    ├── service/
    │   └── ItemManager.java             # Connects both data structures; all business logic
    │
    └── gui/
        ├── MainFrame.java               # Main window with 4 tabs
        ├── AddItemPanel.java            # Tab: Report a lost/found item
        ├── ItemListPanel.java           # Tab: View all items
        ├── SearchPanel.java             # Tab: Search by category or keyword
        ├── UpdateStatusPanel.java       # Tab: Update item status
        └── GUIUtils.java               # Shared button/table styling helpers
```

---

## 👥 Team & Branch Guide

| Branch | Member | Responsibility |
|--------|--------|---------------|
| `main`  | —      | Stable, merged code — do **not** push directly |
| `ozan`  | Ozan   | Data Structures: `ItemNode`, `ItemLinkedList`, `CategoryTreeNode`, `CategoryTree` |
| `arda`  | Arda   | Model & Service: `Item`, `ItemStatus`, `ItemType`, `ItemManager` |
| `demir` | Demir  | GUI: `MainFrame`, `AddItemPanel`, `ItemListPanel`, `SearchPanel`, `UpdateStatusPanel` |

### Workflow

```bash
# Switch to your own branch before making changes
git checkout ozan      # or arda / demir

# After making changes
git add .
git commit -m "your message"
git push origin ozan   # push to your own branch
```

---

## 🗂️ Categories

Items are organized into these predefined categories:

`Electronics` · `Clothing` · `Keys` · `Books` · `Accessories` · `ID / Cards` · `Other`

---

## 📋 Features by Tab

| Tab | Feature |
|-----|---------|
| **All Items** | View all reported items in a table; delete selected item |
| **Report Item** | Form to report a new lost or found item |
| **Search** | Search by category (BST) or by keyword (LinkedList) |
| **Update Status** | Look up an item by ID and change its status |

---

## 🎯 Course Context

**Course:** Data Structures & Algorithms  
**Project Type:** GUI Application  
**Data Structures:** LinkedList (Semester 1) + Binary Search Tree (Semester 2)  
**Group Size:** 3 people
