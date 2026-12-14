# Java DSA Practice (`java-dsa-practice`)

A structured collection of Data Structures and Algorithms (DSA) programs written from scratch in **Java**, focused on building strong programming fundamentals, clean code structure, edge-case handling, and placement interview readiness.

- **Programming Language:** Java (tested on JDK 23)
- **Purpose:** Core Java practice, DSA fundamentals, and technical interview preparation

---

## Repository Structure

```text
java-dsa-practice/
├── Java Basics/
├── Arrays/
├── Strings/
├── Hashing/
├── Searching and Sorting/
├── Linked Lists/
├── Stack and Queue/
├── Recursion/
├── .gitignore
└── README.md
```

Each `.java` file is standalone and includes:
- Clear problem description and approach summary
- Meaningful inline comments
- Time and space complexity analysis
- Edge-case handling (empty, `null`, single-element, negative, or boundary inputs)
- A runnable `main` method with sample test cases

---

## Topics Covered

### 1. Java Basics
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Check Prime Number | [CheckPrimeNumber.java](Java%20Basics/CheckPrimeNumber.java) | $O(\sqrt{n})$ | $O(1)$ |
| 2 | Palindrome Number | [PalindromeNumber.java](Java%20Basics/PalindromeNumber.java) | $O(\log_{10} n)$ | $O(1)$ |
| 3 | Fibonacci Series (Iterative) | [FibonacciSeries.java](Java%20Basics/FibonacciSeries.java) | $O(n)$ | $O(n)$ |
| 4 | Armstrong Number | [ArmstrongNumber.java](Java%20Basics/ArmstrongNumber.java) | $O(d^2)$ | $O(1)$ |

### 2. Arrays
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Second Largest Distinct Element | [SecondLargestElement.java](Arrays/SecondLargestElement.java) | $O(n)$ | $O(1)$ |
| 2 | Move Zeros to End | [MoveZerosToEnd.java](Arrays/MoveZerosToEnd.java) | $O(n)$ | $O(1)$ |
| 3 | Rotate Array Right by K | [RotateArrayByK.java](Arrays/RotateArrayByK.java) | $O(n)$ | $O(1)$ |
| 4 | Maximum Subarray Sum (Kadane's Algorithm) | [MaximumSubarraySum.java](Arrays/MaximumSubarraySum.java) | $O(n)$ | $O(1)$ |

### 3. Strings
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Reverse Words in a String | [ReverseWordsInString.java](Strings/ReverseWordsInString.java) | $O(n)$ | $O(n)$ |
| 2 | Valid Palindrome | [ValidPalindrome.java](Strings/ValidPalindrome.java) | $O(n)$ | $O(1)$ |
| 3 | Valid Anagram | [ValidAnagram.java](Strings/ValidAnagram.java) | $O(n)$ | $O(1)$ |
| 4 | Longest Common Prefix | [LongestCommonPrefix.java](Strings/LongestCommonPrefix.java) | $O(S)$ | $O(1)$ |

### 4. Hashing
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Two Sum | [TwoSum.java](Hashing/TwoSum.java) | $O(n)$ | $O(n)$ |
| 2 | First Non-Repeating Character | [FirstNonRepeatingCharacter.java](Hashing/FirstNonRepeatingCharacter.java) | $O(n)$ | $O(k)$ |
| 3 | Element Frequency Counter | [FrequencyCounter.java](Hashing/FrequencyCounter.java) | $O(n)$ | $O(k)$ |
| 4 | Subarray with Zero Sum | [SubarrayWithZeroSum.java](Hashing/SubarrayWithZeroSum.java) | $O(n)$ | $O(n)$ |

### 5. Searching and Sorting
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Binary Search (Iterative) | [BinarySearch.java](Searching%20and%20Sorting/BinarySearch.java) | $O(\log n)$ | $O(1)$ |
| 2 | First and Last Occurrence | [FirstAndLastOccurrence.java](Searching%20and%20Sorting/FirstAndLastOccurrence.java) | $O(\log n)$ | $O(1)$ |
| 3 | Bubble Sort (Optimized) | [BubbleSort.java](Searching%20and%20Sorting/BubbleSort.java) | $O(n^2)$ worst / $O(n)$ best | $O(1)$ |
| 4 | Merge Sort | [MergeSort.java](Searching%20and%20Sorting/MergeSort.java) | $O(n \log n)$ | $O(n)$ |

### 6. Linked Lists
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Reverse a Singly Linked List | [ReverseLinkedList.java](Linked%20Lists/ReverseLinkedList.java) | $O(n)$ | $O(1)$ |
| 2 | Middle of a Linked List | [MiddleOfLinkedList.java](Linked%20Lists/MiddleOfLinkedList.java) | $O(n)$ | $O(1)$ |
| 3 | Detect Cycle in a Linked List | [DetectCycleInLinkedList.java](Linked%20Lists/DetectCycleInLinkedList.java) | $O(n)$ | $O(1)$ |
| 4 | Merge Two Sorted Linked Lists | [MergeTwoSortedLists.java](Linked%20Lists/MergeTwoSortedLists.java) | $O(n + m)$ | $O(1)$ |

### 7. Stack and Queue
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Valid Parentheses | [ValidParentheses.java](Stack%20and%20Queue/ValidParentheses.java) | $O(n)$ | $O(n)$ |
| 2 | Stack Using Array | [StackUsingArray.java](Stack%20and%20Queue/StackUsingArray.java) | $O(1)$ per operation | $O(\text{capacity})$ |
| 3 | Queue Using Two Stacks | [QueueUsingTwoStacks.java](Stack%20and%20Queue/QueueUsingTwoStacks.java) | Amortized $O(1)$ dequeue | $O(n)$ |
| 4 | Next Greater Element | [NextGreaterElement.java](Stack%20and%20Queue/NextGreaterElement.java) | $O(n)$ | $O(n)$ |

### 8. Recursion
| # | Problem | Solution File | Time Complexity | Space Complexity |
|---|---------|---------------|-----------------|------------------|
| 1 | Factorial Using Recursion | [FactorialRecursion.java](Recursion/FactorialRecursion.java) | $O(n)$ | $O(n)$ |
| 2 | Power Calculation (Binary Exponentiation) | [PowerCalculation.java](Recursion/PowerCalculation.java) | $O(\log |n|)$ | $O(\log |n|)$ |
| 3 | Binary Search (Recursive) | [BinarySearchRecursive.java](Recursion/BinarySearchRecursive.java) | $O(\log n)$ | $O(\log n)$ |
| 4 | Generate All Subsets (Power Set) | [GenerateSubsets.java](Recursion/GenerateSubsets.java) | $O(n \cdot 2^n)$ | $O(n)$ auxiliary |

---

## How to Compile and Run

From the repository root (`java-dsa-practice`), you can compile and run any program individually:

```bash
javac "Arrays/MaximumSubarraySum.java"
java -cp "Arrays" MaximumSubarraySum
```

Or compile into a separate `bin/` directory to keep source folders clean (PowerShell):

```powershell
javac -d bin "Arrays\MaximumSubarraySum.java"
java -cp bin MaximumSubarraySum
```
