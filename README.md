# ADS Assignment 2 - Advanced Data Structures and Algorithms

This repository contains the Java implementation for **Assignment 2** of an Algorithms and Data Structures (ADS) course. The project involves solving a series of core computational problems using various fundamental data structures.

## Repository Contents

The assignment is divided into seven distinct tasks, each focusing on a specific data structure and algorithmic challenge:

1. **[ArrayList] Missing Number Finder (`Task1_ArrayList.java`)**
   - **Problem:** Given an array of $N$ distinct integers ranging from $1$ to $N+1$, find the missing number.
   - **Approach:** Iteratively scans through the expected range and leverages `ArrayList.contains()` to identify the unlisted element.
   - **Complexity:** 
     - **Time:** $\mathcal{O}(N^2)$ — Iterating $N+1$ times, and `contains()` in an ArrayList takes $\mathcal{O}(N)$ time.
     - **Space:** $\mathcal{O}(N)$ — To store the input numbers in the ArrayList.

2. **[LinkedList] Reverse a Singly Linked List (`Task2_LinkedList.java`)**
   - **Problem:** Reverse a singly linked list in-place.
   - **Approach:** Uses an iterative algorithm with three pointers (`prev`, `current`, `next`) to continuously reverse the `next` links of the nodes. 
   - **Complexity:** 
     - **Time:** $\mathcal{O}(N)$ — Traversing the linked list of length $N$ exactly once.
     - **Space:** $\mathcal{O}(1)$ — Reversed in-place using a constant number of pointers.

3. **[Stack] Postfix Expression Evaluator (`Task3_Stack.java`)**
   - **Problem:** Evaluate an arithmetic expression written in postfix notation (Reverse Polish Notation).
   - **Approach:** Iterates through a string of tokens, pushing numerical values onto a `Stack` and sequentially popping two operands to evaluate whenever a mathematical operator (`+`, `-`, `*`, `/`) is encountered.
   - **Complexity:** 
     - **Time:** $\mathcal{O}(N)$ — Processing $N$ tokens in the expression string exactly once.
     - **Space:** $\mathcal{O}(N)$ — In the worst case, storing up to $N$ numbers in the stack.

4. **[Queue] Implement Queue using Stacks (`Task4_Queue.java`)**
   - **Problem:** Implement a customized queue data structure (`MyQueue`) using only two stacks.
   - **Approach:** Uses a main stack for standard `enqueue` operations. For operations requiring Queue-like access (`dequeue` and `peek`), all elements are temporarily reversed into a secondary stack to reveal the "front" element, mathematically mimicking First-In-First-Out (FIFO) properties.
   - **Complexity:** 
     - **Time:** `enqueue` is $\mathcal{O}(1)$. `dequeue` and `peek` are $\mathcal{O}(N)$ because elements are moved back and forth between two stacks.
     - **Space:** $\mathcal{O}(N)$ — For the elements stored in the two stacks.

5. **[HashTable] First Non-Repeating Character (`Task5_HashTable.java`)**
   - **Problem:** Look up the index of the first character in a given string that does not repeat elsewhere.
   - **Approach:** Constructs a `HashMap` to index and count character frequencies in a preliminary string pass, then utilizes a secondary pass to pinpoint the earliest character whose stored frequency is exactly 1.
   - **Complexity:** 
     - **Time:** $\mathcal{O}(N)$ — Traversing the length $N$ string twice. HashMap lookups and insertions average $\mathcal{O}(1)$ time.
     - **Space:** $\mathcal{O}(K)$ — Where $K$ is the number of distinct characters stored in the HashMap (bounded by $\mathcal{O}(1)$ assuming a fixed character set like ASCII).

6. **[Binary Search Tree] Lowest Common Ancestor (`Task6_BST.java`)**
   - **Problem:** Construct a Binary Search Tree (BST), output its in-order traversal, and determine the Lowest Common Ancestor (LCA) of two given node values.
   - **Approach:** Implements standard recursive BST mechanics for insertion and traversal. Formulates the LCA logic by repeatedly advancing down the tree iteratively based solely on whether both target nodes exist uniformly in the left or right subtrees.
   - **Complexity:** 
     - **Time:** LCA logic traverses the height of the tree making it $\mathcal{O}(H)$, which translates to $\mathcal{O}(\log N)$ on average or $\mathcal{O}(N)$ worst-case for heavily skewed trees.
     - **Space:** $\mathcal{O}(1)$ auxiliary space for the iterative LCA search. (Standard $\mathcal{O}(H)$ for recursive BST insertion/traversal due to the call stack).

7. **[Heap] Merge K Sorted Lists (`Task7_Heap.java`)**
   - **Problem:** Merge $K$ separate, pre-sorted singly linked lists into one cohesive sorted list.
   - **Approach:** Initiates a `PriorityQueue` (configured as a Min-Heap) populated by the head pointers of all $K$ lists. This allows continuous logarithmic extraction of the global minimum value to string together the final merged output efficiently.
   - **Complexity:** 
     - **Time:** $\mathcal{O}(N \log K)$ — Extracting and inserting a node into the Priority Queue takes $\mathcal{O}(\log K)$ time, and this is done for all $N$ nodes total across the $K$ lists.
     - **Space:** $\mathcal{O}(K)$ for keeping the Priority Queue populated with up to $K$ list heads at any given time.

## How to Compile and Run

Ensure that you have an updated version of the [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) installed. 

### Compilation

Open your terminal or command prompt window, navigate inside the project's root directory, and compile all files simultaneously:

```bash
javac *.java
```

### Execution

To run a specific task file, invoke the `java` command followed by the respective compiled class name. Below are a few examples:

```bash
# Run Task 1
java Task1_ArrayList

# Run Task 4
java Task4_Queue

# Run Task 7
java Task7_Heap
```

Each script is designed to be interactive within the command line. Upon startup, follow the printed console prompts to input integers, expressions, or commands corresponding to the specific functionality of each data structure being tested.