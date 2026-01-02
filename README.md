# 🛠️ Java Utility Toolkit (TP28)

[![Java Version](https://img.shields.io/badge/Java-11%2B-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](https://opensource.org/licenses/MIT)
[![Build](https://img.shields.io/badge/Build-Maven-red.svg)](https://maven.apache.org/)

A robust collection of Java utility classes designed to simplify common date and string manipulation tasks. This project emphasizes clean code, reliability, and edge-case handling.

---

## 🚀 Overview

The **Java Utility Toolkit** provides developer-friendly methods to handle complex logic in a single line of code. Whether you're calculating leap years or safely slicing strings, these tools ensure your application remains stable and readable.

### ✨ Key Features

-   **📅 Date Utilities**: Advanced logic for Gregorian calendar calculations.
-   **🔤 String Manipulation**: Null-safe and boundary-safe string operations.
-   **🛡️ Reliability**: Designed with defensive programming principles to prevent `NullPointerException` and `IndexOutOfBoundsException`.

---

## 📦 Project Structure

```text
tp28/
└── src/
    └── main/
        └── java/
            └── com/
                └── example/
                    └── tp/
                        ├── DateUtils.java   # Leap year logic
                        └── StringTools.java  # Palindrome & Slicing tools
```

---

## 🛠️ Components

### 1. DateUtils
Simple yet effective date calculations.
-   `isLeapYear(int year)`: Returns `true` if the provided year is a leap year according to the Gregorian calendar.

### 2. StringTools
Safe and flexible string processing.
-   `safeSlice(String s, int start, int end)`: Extracts a substring while automatically handling out-of-bounds indices and null values.
-   `isLoosePalindrome(String s)`: Checks if a string is a palindrome, ignoring spaces and character case (e.g., "A man a plan a canal Panama").

---

## 💻 Usage Examples

### Date Utilities
```java
boolean leap = DateUtils.isLeapYear(2024); // returns true
```

### String Tools
```java
StringTools tools = new StringTools();

// Safe Slicing
String result = tools.safeSlice("Hello World", 0, 50); // returns "Hello World" (no crash!)

// Palindrome Check
boolean isPal = tools.isLoosePalindrome("Race Car"); // returns true
```

---

## 🔧 Technical Details

-   **Language**: Java 11+
-   **Quality Assurance**: Structured for easy integration with **SonarQube** for code quality analysis.
-   **Error Handling**: Uses `IllegalArgumentException` for invalid inputs.

---

## 👤 Author

Developed as part of the **TP28** curriculum, focusing on modularity and code quality.

---

*Note: This project is based on the TP-28-SonarQube-local repository with enhanced documentation and code structure.*
