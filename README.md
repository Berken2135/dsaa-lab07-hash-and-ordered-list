# dsaa-lab07-hash-and-ordered-list

This repository contains the solution for **DSAA Lab 07**.  
The project is a **command-line Java application** that processes documents with links, using hashing and ordered data structures.

---

## Features

### 1. Document Reading & Link Parsing
- Reads document content line by line from **standard input**
- Document reading ends when the line `eod` is encountered
- Extracts links starting with `link=`
- Supports **weighted links**, e.g. `link=abc(5)`
- Valid identifier rule: starts with a letter, then letters, digits or `_`

---

### 2. Ordered Cycled List
- Uses a **two-way cycled ordered list with sentinel**
- Maintains elements in sorted order
- Supports forward and reverse traversal

---

### 3. Hashing and Equality
- Implements `equals()` and `hashCode()` for `Document`
- Hash code based on character sequence with modular arithmetic
- Ensures correct behavior in hash-based collections

---

## Project Structure

```text
dsaa.lab07
├── Main.java
├── Document.java
├── Link.java
├── IWithName.java
└── TwoWayCycledOrderedListWithSentinel.java
```