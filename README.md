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

> ⚠️ If the project has not been built before, run:

>##### **Windows:**
>``` bash
>    javac -d .\out\production\legion (Get-ChildItem -Recurse -Filter *.java -Path .\src\main\java\university\jala\programming2\capstone\ | ForEach-Object {$_.FullName})
>```

>##### **Linux/Mac:**
>``` bash
>    javac -d ./out/production/legion ./src/main/java/university/jala/programming2/capstone/**/*.java
>```
>
>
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

### `s` - Waiting time between steps.

Value to set in `Thread.sleep(value)`

- The value must be always an integer number.
- It has not a predefined value.
- It is necessary to run the project.

## 📂 Project Structure

```
Legion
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
                            │       ParametersRereference.java
                            │       Size.java
                            │       SleeperTime.java
                            │       ToolBox.java
                            │       Units.java
                            │       
                            ├───soldiers
                            │   │   Soldier.java
                            │   │   Soldiers.java
                            │   │   SoldiersManager.java
                            │   │   
                            │   └───units
                            │           Commander.java
                            │           Infantry.java
                            │           Medic.java
                            │           Sniper.java
                            │           Tank.java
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

## 📚 Algoritmos de Ordenamiento Implementados

El proyecto incluye los siguientes algoritmos de ordenamiento, utilizados para organizar las tropas en el campo de batalla:

- **Selection Sort (Selección)**  
  Ordena comparando elementos y seleccionando el más pequeño (o más grande) en cada iteración.  
  [Más info](https://www.geeksforgeeks.org/selection-sort/)

- **Bubble Sort (Burbuja)**  
  Ordena intercambiando elementos adyacentes si están en el orden incorrecto.  
  [Más info](https://www.geeksforgeeks.org/bubble-sort/)

- **Insertion Sort (Inserción)**  
  Ordena construyendo gradualmente una lista ordenada, insertando cada elemento en su posición correcta.  
  [Más info](https://www.geeksforgeeks.org/insertion-sort/)

- **Counting Sort (Conteo)**  
  Ordena contando el número de ocurrencias de cada elemento y posicionándolos directamente.  
  [Más info](https://www.geeksforgeeks.org/counting-sort/)

---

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

#### Reference:

```
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main a=x t=x o=x u=n,n,n,n,n f=n s=n
```

##### Run example:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main 
```

---

### Execution examples and expected outputs:

#### Example 1:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main a=i t=n o=s r=1,1,4,7,10 f=10 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Insertion Sort Algorithm
        t = Numbers list
        o = To south
        r = 1, 1, 4, 7, 10
        s = 500ms
        f = 10

 -Original:
 40 40 20  *  *  *  *  *  *  *
  *  *  * 20  *  *  *  *  * 40
  *  *  *  *  *  *  * 40  *  *
  *  *  *  * 40  * 30  * 40  *
  *  *  *  *  *  *  *  *  * 30
  *  *  *  *  *  *  *  *  *  *
  * 20  *  * 40 30  *  *  * 30
  *  *  *  *  *  *  *  *  *  *
  * 20  *  *  *  0  *  * 30  *
  * 30  * 30 40  *  * 40 40 10
```

##### Expected final output:

```
 -Sorted:
  0  *  *  *  *  *  *  *  *  *
 10  *  *  *  *  *  *  *  *  *
 20 20 20 20  *  *  *  *  *  *
 30 30 30 30 30 30 30  *  *  *
 40 40 40 40 40 40 40 40 40 40
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
```

#### Example 2:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main a=i t=c o=s u=1,2,5,5,10 f=10 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Insertion Sort Algorithm
        t = Characters list
        o = To south
        u = 1, 2, 5, 5, 10
        s = 500ms
        f = 10

 -Original:
  *  *  T  *  S  *  *  C  *  *
  *  *  *  *  *  *  *  *  S  *
  *  T  I  *  *  S  T  *  *  I
  S  *  *  *  *  *  *  I  *  *
  M  *  I  *  *  *  *  *  *  *
  M  *  *  *  *  *  *  *  *  *
  *  *  *  *  I  T  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  T  *  *  I  *  *  S  I  *  I
  *  *  *  *  I  *  *  I  *  *
```

##### Expected final output:

```
 -Sorted:
  C  *  *  *  *  *  *  *  *  *
  M  M  *  *  *  *  *  *  *  *
  T  T  T  T  T  *  *  *  *  *
  S  S  S  S  S  *  *  *  *  *
  I  I  I  I  I  I  I  I  I  I
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
```

#### Example 3:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main a=s t=c o=n u=1,2,5,5,10 f=10 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Selection Sort Algorithm
        t = Characters list
        o = To north
        u = 1, 2, 5, 5, 10
        s = 500ms
        f = 10

 -Original:
  *  *  *  *  *  *  S  *  *  *
  *  *  S  *  *  T  T  *  *  M
  *  *  *  T  *  *  *  I  *  *
  I  *  T  *  *  *  I  I  *  *
  *  *  *  *  *  *  I  *  *  *
  S  *  *  *  *  *  *  *  I  *
  *  *  S  *  *  *  *  I  *  *
  *  *  *  *  *  T  *  *  *  C
  *  *  I  *  *  *  *  S  *  *
  *  I  *  *  *  *  I  *  *  M
```

##### Expected final output:

```
 -Sorted:
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  *  *  *  *  *  *  *  *  *  *
  I  I  I  I  I  I  I  I  I  I
  S  S  S  S  S  *  *  *  *  *
  T  T  T  T  T  *  *  *  *  *
  M  M  *  *  *  *  *  *  *  *
  C  *  *  *  *  *  *  *  *  *
```

#### Example 4:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main a=B t=c o=e u=1,2,5,5,10 f=6 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Bubble Sort Algorithm
        t = Characters list
        o = To east
        u = 1, 2, 5, 5, 10
        s = 500ms
        f = 6

 -Original:
  *  *  *  S  T  T
  T  *  *  T  S  C
  I  I  T  *  I  I
  *  *  M  *  I  *
  I  S  I  S  I  *
  *  M  I  I  S  *
```

##### Expected final output:

```
 -Sorted:
  *  *  *  *  I  *
  *  *  T  S  I  *
  *  *  T  S  I  I
  *  *  T  S  I  I
  *  M  T  S  I  I
  C  M  T  S  I  I
```

#### Example 5: `Size error`

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main  a=c t=c o=e u=1,2,5,5,13 f=6 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Counting Sort Algorithm
        t = Characters list
        o = To east
        u = 1, 2, 5, 5, 13
        s = 500ms
        f = 6

 -Original:
  I  M  *  *  S  M
  C  *  S  I  T  I
  S  I  *  *  *  *
  I  I  I  S  T  *
  I  I  I  T  I  I
  I  T  S  *  T  *
```

##### Expected final output:

```
Setting the soldiers on the battlefield...
Step: 51
────┐
    │   C  *  *  *  *  *
    │   M  M  *  *  *  *
    │   T  T  T  T  T  *
    │   S  S  S  S  S  *
    │   I  I  I  I  I  I
    │   I  I  I  I  I  I

Exception in thread "main" java.lang.IllegalArgumentException: Too many soldiers to fit in board of size 6x6
```

#### Example 6:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main  a=c t=c o=w u=1,1,2,3,5 f=6 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Counting Sort Algorithm
        t = Characters list
        o = To west
        u = 1, 1, 2, 3, 5
        s = 500ms
        f = 6

 -Original:
  *  *  *  *  *  *
  *  *  I  *  C  *
  *  S  *  *  I  *
  I  *  *  M  S  T
  S  *  *  I  T  *
  *  *  *  *  I  *
```

##### Expected final output:

```
 -Sorted:
  *  *  *  *  *  *
  *  I  *  *  *  *
  *  I  *  *  *  *
  *  I  S  *  *  *
  *  I  S  T  *  *
  *  I  S  T  M  C
```

#### Example 7: `Arguments error`

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main  a=c t=c o=ajs u=1,2,5,5,13 f=6 s=500
```

##### Expected output:

```
Exception in thread "main" java.lang.IllegalArgumentException: Invalid orientation value: ajs
```

#### Example 8:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main  a=i o=w t=c u=1,1,2,3,5 f=6 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Insertion Sort Algorithm
        t = Characters list
        o = To west
        u = 1, 1, 2, 3, 5
        s = 500ms
        f = 6

 -Original:
  *  *  M  *  *  T
  *  *  C  *  *  *
  *  I  I  *  *  *
  *  *  I  *  I  *
  S  *  S  S  T  *
  *  *  *  *  I  *
```

##### Expected final output:

```
 -Sorted:
  *  *  *  *  *  *
  *  I  *  *  *  *
  *  I  *  *  *  *
  *  I  S  *  *  *
  *  I  S  T  *  *
  *  I  S  T  M  C
```

#### Example 9:

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main  a=i o=w t=n r=1,1,2,3,5 f=6 s=500
```

##### Expected initial output:

```
Parameters: 
        a = Insertion Sort Algorithm
        t = Numbers list
        o = To west
        r = 1, 1, 2, 3, 5
        s = 500ms
        f = 6

 -Original:
  *  *  *  * 40  *
  *  0 30 10 20  *
  *  * 30  *  *  *
  *  * 40  * 30  *
 40  *  *  * 40  *
  *  *  *  * 40 20
```

##### Expected final output:

```
 -Sorted:
  *  *  *  *  *  *
  * 40  *  *  *  *
  * 40  *  *  *  *
  * 40 30  *  *  *
  * 40 30 20  *  *
  * 40 30 20 10  0
```

#### Example 10: `Not arguments error`

``` bash
    java -cp ".\out\production\legion" university.jala.programming2.capstone.Main
```

##### Expected output:

```
Exception in thread "main" java.lang.IllegalArgumentException: To run the program, 5 parameters are required, or 6 if size is specified. Please check the number of parameters entered.
```