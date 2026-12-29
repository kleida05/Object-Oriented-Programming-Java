# Programming Coursework

A collection of university programming projects, starting with pointers and recursion in C and moving on to object-oriented design in Java.

| # | Project | Language | Main topics |
|---|---------|----------|-------------|
| 1 | Linked Lists and Recursion | C (Code::Blocks) | Pointers, iteration, recursion |
| 2 | Medication Prescription Management System | Java (Eclipse) | Classes, encapsulation, object relationships |
| 3 | Real Estate Management System | Java (Eclipse) | Inheritance, polymorphism, generics, reflection |

---

## Structured Programming - C

### 1. Linked Lists and Recursion

Two console programs that work on singly linked lists of integers.

#### Removing duplicates and moving a node

The program reads *N* integers, inserting each one at the head of the list, so they are stored in reverse input order. It then asks for a number `n` and, using only iteration:

* removes every duplicate of `n`, keeping its first occurrence
* moves the node holding that occurrence to the end of the list
* leaves the list unchanged if `n` is not found, and reports what happened in every case

```c
struct listNode * removeDupl_and_PushBack(struct listNode * head, int number);
```

Example:

```
Input:          2 2 3 2 4
Stored list:    4 2 3 2 2
Search for:     2
Result:         4 3 2
```

#### Recursive sum of odd numbers

Here the integers are stored in input order. For each node, a recursive function checks whether the square of its value is greater than the sum of the odd values that follow it.

```c
int checkSumOfOdds(struct listNode * node);
```

The function returns the sum of the odd values after `node`. It uses no loops, global or static variables, or helper functions, and traverses the list only once. Results are printed in reverse order while the recursion unwinds, as `value[sum](result)`.

```
List:     1 2 3 4 5
Output:   5[0](Yes) 4[5](Yes) 3[5](Yes) 2[8](No) 1[8](No)
```

---

## Object-Oriented Programming - Java

### 2. Medication Prescription Management System

A menu-driven console application for electronic prescriptions, covering insured patients, doctors, medications and prescription records. All data is kept in memory, and some sample records are loaded at startup.

**Features**

* Register patients, medications and doctors
* Create prescriptions with up to 4 medications each, with automatic ID, creation date and total cost
* Search prescriptions by patient (AMKA, the Greek social security number), doctor (license number), medication (code) or execution period
* Print the lists of patients, medications, doctors and prescriptions
* Delete a patient together with all of their prescriptions

**Design**

* Separate classes for patients, doctors, medications, prescriptions and the management system
* Each object is stored in one place and referenced wherever it is needed
* The `main` class handles only the interface (initialization, menu, input and output)

---

### 3. Real Estate Management System

A menu-driven console application, similar to a land registry, that manages properties, their owners and ownership titles. A property can have several owners, each holding a title with an ownership percentage and type (full ownership, bare ownership or usufruct).

**Class hierarchies**

```
Owner                     Property
├── Individual            ├── Land plot
└── Business              └── Building
                              ├── Apartment
                              └── Detached house
```

**Features**

* Search properties by code and owners by AFM (tax ID number)
* Print all properties, or only those of a given category
* Register new ownership titles with automatically generated codes
* List titles by property or by owner
* Calculate the total value of an owner's property
* Calculate an owner's annual ENFIA (Greek property tax)

**Sorted list with category filtering**

`EnhancedSortedList` is a generic list that extends the course's `SortedList`. Its `printItemsInHierarchy(String className)` method uses reflection to print only the items that belong to the given class or one of its subclasses:

```java
Class.forName(className).isInstance(item)
```

Owners, properties and titles are each stored in such a list. No ready-made Java collection classes are used.

---

## How to Run

**C programs**

Open the source file in Code::Blocks and select *Build and Run*, or compile from a terminal:

```bash
gcc -Wall -o program <source_file>.c
./program
```

**Java projects**

1. In Eclipse, choose *File > Import > General > Existing Projects into Workspace*.
2. Select the project folder or `.zip` file.
3. Run the class that contains the `main` method.

