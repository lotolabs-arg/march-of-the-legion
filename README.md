# 🎖️ March of the Legion

Military troop simulator in **Java** inspired by **RTS (Real Time Strategy)**
mechanics, developed as a final project for **[Oficial - ES] - Programación 2 - CSPR-124**.  
The system applies principles of **Object-Oriented Programming (OOP)** to
model troops and uses **sorting algorithms** to organize them on a battlefield.

---

## 📌 Project Objectives

- Implement classes and interfaces to model troops (Infantry, Tanks, Medics, Snipers, Commanders, etc.).
- Apply **inheritance, polymorphism, encapsulation, and abstraction**.
- Use data structures like **lists and matrices** to represent the battlefield.
- Implement **at least 4 sorting algorithms**.
- Parameterize execution via **CLI (Command Line Interface)**.
- Validate inputs, handle exceptions, and ensure robustness.
- Measure **execution time of algorithms**.
- Provide **initial and final visualization of the battlefield**.

---

## 🚀 Execution

The program is executed from the terminal with parameters in `key=value` format.

Example:

```
a=i t=c o=n u=1,2,5,5,10 f=10 s=1000
```

---

## 🔑 Available Parameters

### `a` – Algorithm

Sorting algorithm selection:

- `S` → Selection Sort
- `B` → Bubble Sort
- `I` → Insertion Sort
- `M` → Merge Sort _(not implemented yet)_
- `Q` → Quick Sort _(not implemented yet)_
- `H` → Heap Sort _(not implemented yet)_
- `C` → Counting Sort
- `R` → Radix Sort _(not implemented yet)_

---

### `t` – Type

Type of input list:

- `C` → Characters (`a-j` Commander, `k-t` Medic, `u-z` Tank, `K-N` Sniper, `O-X` Infantry). <br>
  The current usages are: (`C` Commander, `M` Medic, `T` Tank, `S` Sniper, `I` Infantry). _To fit the 7th lab - "Avance
  Capstone"_ <br>
- `N` → Numbers (`0-9` Commander, `10-19` Medic, `20-29` Tank, `30-39` Sniper, `40-49` Infantry). <br>
  The current usages are: (`0` Commander, `10` Medic, `20` Tank, `30` Sniper, `40` Infantry). _To fit the 7th lab - "
  Avance Capstone"_ <br>

---

### `o` – Orientation

Battlefield orientation for sorting:

- `N` → South to North
- `S` → North to South
- `E` → West to East
- `W` → East to West

---

### `u` or `r` – Units

Troop distribution by role (integer array).

Example:

```
u=2,2,5,4,10
```

Means:

- `2` Commanders
- `2` Medics
- `5` Tanks
- `4` Snipers
- `10` Infantry

---

### `f` – Battlefield size

Size of the battlefield (`NxN`):

- Valid range: `5 ≤ N ≤ 1000`
- Default: `10`
- _This parameter can be omitted to use the default value._

Example:

```
f=10   # creates a 10x10 battlefield
```

### `s` - To wait time between each step.

Value to set in `Thread.sleep(value)`

- The value must be always an integer number.
- It has not a predefined value.
- It is necessary to run the project.

## 📂 Project Structure

```
────Legion
│   git.iml
│   README.md
│
├───.idea
│       .gitignore
│       misc.xml
│       modules.xml
│       vcs.xml
│       workspace.xml
│
└───src
    └───main
        └───java
            └───university
                └───jala
                    └───programming2
                        └───capstone
                            │   Main.java
                            │
                            ├───algorithms
                            │       BubbleSortAlgorithm.java
                            │       CountingSortAlgorithm.java
                            │       InsertionSortAlgorithm.java
                            │       Rotator.java
                            │       SelectionSortAlgorithm.java
                            │       SortingAlgorithm.java
                            │
                            ├───parameters
                            │       Algorithm.java
                            │       ListType.java
                            │       ListTypes.java
                            │       Orientation.java
                            │       Orientations.java
                            │       Parameter.java
                            │       ParameterProcessor.java
                            │       ParametersRereference.java
                            │       Size.java
                            │       SleeperTime.java
                            │       Units.java
                            │
                            ├───soldiers
                            │   │   Soldier.java
                            │   │   Soldiers.java
                            │   │
                            │   └───units
                            │           Commander.java
                            │           Infantry.java
                            │           Medic.java
                            │           Sniper.java
                            │           Tank.java
                            │
                            ├───troop
                            │       Troop.java
                            │
                            └───utils
                                    ArrayTools.java
                                    Manager.java
```

---

## 🧑‍💻 Authors

Project developed at **Jala University | [Oficial - ES] - Programación 2 - CSPR-124**  
by: <br>

- Toloza Leonel Alejandro (Cohort 5 T1/2025 - Arg.) <br>
  Student ID: STU-953.ARG-C5 <br>
  Institutional Email: Leonel.Toloza0125@jala.university

Instructors:

- Professor: Orlando Alarcón (Group A)
- Practitioner: Jhonatan Mamani (Section D)

---

## Extra info.

### Algorithms (unimplemented)

- `"M"` o `"m"` -> Merge sort (combinación)
- `"Q"` o `"q"` -> Quick sort (rápida)
- `"H"` o `"h"` -> Heap sort (montón)
- `"R"` o `"r"` -> Radix sort (raíz)

### Already implemented algorithms

- `"S"` o `"s"` -> Selection sort (selección)
- `"B"` o `"b"` -> Bubble sort (burbuja)
- `"I"` o `"i"` -> Insertion sort (inserción)
- `"C"` o `"c"` -> Counting sort (conteo)

---

### Command CLI:

``` 
java university.jala.programming2.capstone.Main a=x t=x o=x r=n,n,n,n,n f=n
```

