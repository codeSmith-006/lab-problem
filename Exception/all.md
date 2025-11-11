# Java Exception Handling Exercises

This README contains 7 Java exercise statements followed by solutions. Each section shows the **question**, then a separator line, and then the **solution (code + sample output / notes)** in Markdown format.

---

# 1) Multiple Catch Blocks — CatchExercise

**Question:**
Write a java program using multiple catch blocks. Create a class `CatchExercise` inside the try block declare an array `a[]` and initialize with value `a[5] = 30/5;` . In each catch block show `ArithmeticException` and `ArrayIndexOutOfBoundsException`.

Test Data:

```
a[5] = 30/5;
```

**Expected Output:**

```
ArrayIndexOutOfBoundsException occurs
Rest of the code
```

---

**Solution:**

```java
// CatchExercise.java
public class CatchExercise {
    public static void main(String[] args) {
        try {
            int[] a = new int[5];
            a[5] = 30 / 5; // valid arithmetic, invalid index
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception occurs");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException occurs");
        } finally {
            System.out.println("Rest of the code");
        }
    }
}
```

**Notes / Output:**

```
ArrayIndexOutOfBoundsException occurs
Rest of the code
```

---

# 2) Square Root Calculator with try..catch

**Question:**
Create a program to ask the user for a real number and display its square root. Errors must be trapped using `try..catch`.

**Sample Output:**

```
Enter a real number: 25
The square root of 25.0 is 5.0
Enter a real number: -9
Cannot compute the square root of a negative number.
Enter a real number: abc
Error: Invalid input. Please enter a valid real number.
```

---

**Solution:**

```java
// SquareRootCalculator.java
import java.util.Scanner;

public class SquareRootCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a real number: ");
        String input = sc.nextLine();

        try {
            double number = Double.parseDouble(input);
            if (number < 0) {
                System.out.println("Cannot compute the square root of a negative number.");
            } else {
                double result = Math.sqrt(number);
                System.out.println("The square root of " + number + " is " + result);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter a valid real number.");
        }
        sc.close();
    }
}
```

**Notes / Sample runs:**

* Input `25` → `The square root of 25.0 is 5.0`
* Input `-9` → `Cannot compute the square root of a negative number.`
* Input `abc` → `Error: Invalid input. Please enter a valid real number.`

---

# 3) Throw and Catch an Exception

**Question:**
Write a Java program that throws an exception and catch it using a try-catch block.

**Sample Output:**

```
Exception caught: This is a custom exception message!
```

---

**Solution:**

```java
// ThrowExample.java
public class ThrowExample {
    public static void main(String[] args) {
        try {
            throw new Exception("This is a custom exception message!");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
```

---

# 4) Method that throws when number is odd

**Question:**
Write a Java program to create a method that takes an integer as a parameter and throws an exception if the number is odd.

**Sample Output:**

```
The number 7 is odd!
The number 8 is even.
```

---

**Solution:**

```java
// OddNumberChecker.java
public class OddNumberChecker {
    public static void checkNumber(int number) throws Exception {
        if (number % 2 != 0) {
            throw new Exception("The number " + number + " is odd!");
        } else {
            System.out.println("The number " + number + " is even.");
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(7);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            checkNumber(8);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

---

# 5) Method that reads a file and throws if file not found

**Question:**
Write a Java program to create a method that reads a file and throws an exception if the file is not found.

**Sample Output:**

```
Error: The file 'sample.txt' was not found.
```

---

**Solution:**

```java
// FileNotFoundExample.java
import java.io.*;

public class FileNotFoundExample {
    public static void readFile(String filename) throws FileNotFoundException {
        File file = new File(filename);
        if (!file.exists()) {
            throw new FileNotFoundException("The file '" + filename + "' was not found.");
        }
        // If you want to actually read, add reading logic here
    }

    public static void main(String[] args) {
        String filename = "sample.txt";
        try {
            readFile(filename);
            System.out.println("File found successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

# 6) Read numbers from file and throw if any positive

**Question:**
Write a Java program that reads a list of numbers from a file and throws an exception if any of the numbers are positive.

**Sample Input (`numbers.txt`):**

```
-5
-2
3
-8
0
```

**Sample Output:**

```
Error: The file contains a positive number: 3
```

Or if no positive numbers:

```
The file contains only non-positive numbers.
```

---

**Solution:**

```java
// PositiveNumberCheck.java
import java.io.*;

class PositiveNumberException extends Exception {
    public PositiveNumberException(int number) {
        super("Error: The file contains a positive number: " + number);
    }
}

public class PositiveNumberCheck {
    public static void checkNumbers(String filename) throws IOException, PositiveNumberException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                int num = Integer.parseInt(line);
                if (num > 0) {
                    throw new PositiveNumberException(num);
                }
            }
            System.out.println("The file contains only non-positive numbers.");
        }
    }

    public static void main(String[] args) {
        String filename = "numbers.txt";
        try {
            checkNumbers(filename);
        } catch (PositiveNumberException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
```

---

# 7) Throw custom exception if file is empty

**Question:**
Write a Java program that reads a file and throws an exception if the file is empty. If the file has no content, the program will throw a custom exception indicating that the file is empty.

**Sample Output:**

```
Error: The file 'maybeEmpty.txt' is empty.
```

---

**Solution:**

```java
// EmptyFileExceptionExample.java
import java.io.*;
import java.nio.file.*;

class EmptyFileException extends Exception {
    public EmptyFileException(String filename) {
        super("Error: The file '" + filename + "' is empty.");
    }
}

public class EmptyFileExceptionExample {
    public static void readFileOrThrowIfEmpty(String filename) throws IOException, EmptyFileException {
        Path path = Paths.get(filename);
        if (!Files.exists(path)) {
            throw new FileNotFoundException("File not found: " + filename);
        }

        long size = Files.size(path);
        if (size == 0) {
            throw new EmptyFileException(filename);
        }

        boolean hasNonWhitespace = false;
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    hasNonWhitespace = true;
                    System.out.println(line);
                }
            }
        }

        if (!hasNonWhitespace) {
            throw new EmptyFileException(filename);
        }
    }

    public static void main(String[] args) {
        String filename = "maybeEmpty.txt";
        try {
            readFileOrThrowIfEmpty(filename);
        } catch (EmptyFileException efe) {
            System.out.println(efe.getMessage());
        } catch (FileNotFoundException fnfe) {
            System.out.println("Error: The file '" + filename + "' was not found.");
        } catch (IOException ioe) {
            System.err.println("I/O error: " + ioe.getMessage());
        }
    }
}
```

---

## Notes

* Save each class in its own `.java` file with the filename matching the public class name.
* Compile with `javac ClassName.java` and run with `java ClassName`.
* For file-based programs, place the example files in the program working directory or update the filename variable to an absolute path.

If you want this saved as a downloadable `README.md` file or modified (shorter explanations, added tests, or combined into one demo program), tell me and I will update it.






# Java Exception Handling Exercises

This README contains 7 Java exercise statements followed by solutions. Each section shows the **question**, then a separator line, and then the **solution (code + sample output / notes)** in Markdown format.

---

# 1) Multiple Catch Blocks — CatchExercise

**Question:**
Write a java program using multiple catch blocks. Create a class `CatchExercise` inside the try block declare an array `a[]` and initialize with value `a[5] = 30/5;` . In each catch block show `ArithmeticException` and `ArrayIndexOutOfBoundsException`.

Test Data:

```
a[5] = 30/5;
```

**Expected Output:**

```
ArrayIndexOutOfBoundsException occurs
Rest of the code
```

---

**Solution:**

```java
// CatchExercise.java
public class CatchExercise {
    public static void main(String[] args) {
        try {
            int[] a = new int[5];
            a[5] = 30 / 5; // valid arithmetic, invalid index
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception occurs");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException occurs");
        } finally {
            System.out.println("Rest of the code");
        }
    }
}
```

**Notes / Output:**

```
ArrayIndexOutOfBoundsException occurs
Rest of the code
```

---

# 2) Square Root Calculator with try..catch

**Question:**
Create a program to ask the user for a real number and display its square root. Errors must be trapped using `try..catch`.

**Sample Output:**

```
Enter a real number: 25
The square root of 25.0 is 5.0
Enter a real number: -9
Cannot compute the square root of a negative number.
Enter a real number: abc
Error: Invalid input. Please enter a valid real number.
```

---

**Solution:**

```java
// SquareRootCalculator.java
import java.util.Scanner;

public class SquareRootCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a real number: ");
        String input = sc.nextLine();

        try {
            double number = Double.parseDouble(input);
            if (number < 0) {
                System.out.println("Cannot compute the square root of a negative number.");
            } else {
                double result = Math.sqrt(number);
                System.out.println("The square root of " + number + " is " + result);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter a valid real number.");
        }
        sc.close();
    }
}
```

**Notes / Sample runs:**

* Input `25` → `The square root of 25.0 is 5.0`
* Input `-9` → `Cannot compute the square root of a negative number.`
* Input `abc` → `Error: Invalid input. Please enter a valid real number.`

---

# 3) Throw and Catch an Exception

**Question:**
Write a Java program that throws an exception and catch it using a try-catch block.

**Sample Output:**

```
Exception caught: This is a custom exception message!
```

---

**Solution:**

```java
// ThrowExample.java
public class ThrowExample {
    public static void main(String[] args) {
        try {
            throw new Exception("This is a custom exception message!");
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
```

---

# 4) Method that throws when number is odd

**Question:**
Write a Java program to create a method that takes an integer as a parameter and throws an exception if the number is odd.

**Sample Output:**

```
The number 7 is odd!
The number 8 is even.
```

---

**Solution:**

```java
// OddNumberChecker.java
public class OddNumberChecker {
    public static void checkNumber(int number) throws Exception {
        if (number % 2 != 0) {
            throw new Exception("The number " + number + " is odd!");
        } else {
            System.out.println("The number " + number + " is even.");
        }
    }

    public static void main(String[] args) {
        try {
            checkNumber(7);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            checkNumber(8);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

---

# 5) Method that reads a file and throws if file not found

**Question:**
Write a Java program to create a method that reads a file and throws an exception if the file is not found.

**Sample Output:**

```
Error: The file 'sample.txt' was not found.
```

---

**Solution:**

```java
// FileNotFoundExample.java
import java.io.*;

public class FileNotFoundExample {
    public static void readFile(String filename) throws FileNotFoundException {
        File file = new File(filename);
        if (!file.exists()) {
            throw new FileNotFoundException("The file '" + filename + "' was not found.");
        }
        // If you want to actually read, add reading logic here
    }

    public static void main(String[] args) {
        String filename = "sample.txt";
        try {
            readFile(filename);
            System.out.println("File found successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

# 6) Read numbers from file and throw if any positive

**Question:**
Write a Java program that reads a list of numbers from a file and throws an exception if any of the numbers are positive.

**Sample Input (`numbers.txt`):**

```
-5
-2
3
-8
0
```

**Sample Output:**

```
Error: The file contains a positive number: 3
```

Or if no positive numbers:

```
The file contains only non-positive numbers.
```

---

**Solution:**

```java
// PositiveNumberCheck.java
import java.io.*;

class PositiveNumberException extends Exception {
    public PositiveNumberException(int number) {
        super("Error: The file contains a positive number: " + number);
    }
}

public class PositiveNumberCheck {
    public static void checkNumbers(String filename) throws IOException, PositiveNumberException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                int num = Integer.parseInt(line);
                if (num > 0) {
                    throw new PositiveNumberException(num);
                }
            }
            System.out.println("The file contains only non-positive numbers.");
        }
    }

    public static void main(String[] args) {
        String filename = "numbers.txt";
        try {
            checkNumbers(filename);
        } catch (PositiveNumberException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
```

---

# 7) Throw custom exception if file is empty

**Question:**
Write a Java program that reads a file and throws an exception if the file is empty. If the file has no content, the program will throw a custom exception indicating that the file is empty.

**Sample Output:**

```
Error: The file 'maybeEmpty.txt' is empty.
```

---

**Solution:**

```java
// EmptyFileExceptionExample.java
import java.io.*;
import java.nio.file.*;

class EmptyFileException extends Exception {
    public EmptyFileException(String filename) {
        super("Error: The file '" + filename + "' is empty.");
    }
}

public class EmptyFileExceptionExample {
    public static void readFileOrThrowIfEmpty(String filename) throws IOException, EmptyFileException {
        Path path = Paths.get(filename);
        if (!Files.exists(path)) {
            throw new FileNotFoundException("File not found: " + filename);
        }

        long size = Files.size(path);
        if (size == 0) {
            throw new EmptyFileException(filename);
        }

        boolean hasNonWhitespace = false;
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    hasNonWhitespace = true;
                    System.out.println(line);
                }
            }
        }

        if (!hasNonWhitespace) {
            throw new EmptyFileException(filename);
        }
    }

    public static void main(String[] args) {
        String filename = "maybeEmpty.txt";
        try {
            readFileOrThrowIfEmpty(filename);
        } catch (EmptyFileException efe) {
            System.out.println(efe.getMessage());
        } catch (FileNotFoundException fnfe) {
            System.out.println("Error: The file '" + filename + "' was not found.");
        } catch (IOException ioe) {
            System.err.println("I/O error: " + ioe.getMessage());
        }
    }
}
```

---

## Notes

* Save each class in its own `.java` file with the filename matching the public class name.
* Compile with `javac ClassName.java` and run with `java ClassName`.
* For file-based programs, place the example files in the program working directory or update the filename variable to an absolute path.

If you want this saved as a downloadable `README.md` file or modified (shorter explanations, added tests, or combined into one demo program), tell me and I will update it.

---

# 9) Throw exception if string has no vowels

**Question:**
Write a Java program to create a method that takes a string as input and throws an exception if the string does not contain vowels.

**Sample Output:**

```
The string 'rhythm' does not contain any vowels.
The string 'hello' contains vowels.
```

---

**Solution:**

```java
// VowelChecker.java
public class VowelChecker {
    public static void checkForVowels(String s) throws Exception {
        if (s == null) s = "";
        String lower = s.toLowerCase();
        if (!(lower.contains("a") || lower.contains("e") || lower.contains("i") || lower.contains("o") || lower.contains("u"))) {
            throw new Exception("The string '" + s + "' does not contain any vowels.");
        } else {
            System.out.println("The string '" + s + "' contains vowels.");
        }
    }

    public static void main(String[] args) {
        try {
            checkForVowels("rhythm");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            checkForVowels("hello");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

---

# 10) Catching Exceptions with Superclasses (ExceptionA, ExceptionB, ExceptionC)

**Question:**
Use inheritance to create an exception superclass (`ExceptionA`) and subclasses `ExceptionB` and `ExceptionC`, where `ExceptionB` inherits from `ExceptionA` and `ExceptionC` inherits from `ExceptionB`. Demonstrate that a catch block for type `ExceptionA` catches exceptions of types `ExceptionB` and `ExceptionC`.

---

**Solution:**

```java
// ExceptionHierarchyDemo.java
class ExceptionA extends Exception {}
class ExceptionB extends ExceptionA {}
class ExceptionC extends ExceptionB {}

public class ExceptionHierarchyDemo {
    public static void main(String[] args) {
        // Throw ExceptionB
        try {
            throw new ExceptionB();
        } catch (ExceptionA e) {
            System.out.println("Caught by ExceptionA handler: " + e.getClass().getSimpleName());
        }

        // Throw ExceptionC
        try {
            throw new ExceptionC();
        } catch (ExceptionA e) {
            System.out.println("Caught by ExceptionA handler: " + e.getClass().getSimpleName());
        }
    }
}
```

**Sample Output:**

```
Caught by ExceptionA handler: ExceptionB
Caught by ExceptionA handler: ExceptionC
```

---

# 11) Catching Exceptions Using Class Exception

**Question:**
Write a program that demonstrates how various exceptions are caught with `catch (Exception exception)`. Define classes `ExceptionA` (which inherits from `Exception`) and `ExceptionB` (which inherits from `ExceptionA`). In your program, create `try` blocks that throw exceptions of types `ExceptionA`, `ExceptionB`, `NullPointerException` and `IOException`. All exceptions should be caught with catch blocks specifying type `Exception`.

---

**Solution:**

```java
// CatchAllDemo.java
import java.io.IOException;

class ExceptionA extends Exception {}
class ExceptionB extends ExceptionA {}

public class CatchAllDemo {
    public static void main(String[] args) {
        // ExceptionA
        try {
            throw new ExceptionA();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }

        // ExceptionB
        try {
            throw new ExceptionB();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }

        // NullPointerException
        try {
            throw new NullPointerException();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }

        // IOException
        try {
            throw new IOException();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
    }
}
```

**Sample Output:**

```
Caught: ExceptionA
Caught: ExceptionB
Caught: NullPointerException
Caught: IOException
```

---

# 12) Order of catch Blocks

**Question:**
Write a program that shows that the order of `catch` blocks is important. If you try to catch a superclass exception type before a subclass type, the compiler should generate errors.

---

**Solution / Explanation:**

In Java the more specific (subclass) exceptions must appear before their superclasses. The following code demonstrates the correct and incorrect ordering:

```java
// OrderOfCatch.java
public class OrderOfCatch {
    public static void main(String[] args) {
        try {
            int[] a = new int[1];
            System.out.println(a[5]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException ex) { // specific first - correct
            System.out.println("caught specific");
        } catch (RuntimeException ex) { // superclass later - correct
            System.out.println("caught runtime");
        }

        // The following ordering would cause a compile-time error if uncommented:
        // try {
        //     int[] a = new int[1];
        //     System.out.println(a[5]);
        // } catch (RuntimeException ex) { // superclass first - causes unreachable catch
        //     System.out.println("caught runtime");
        // } catch (ArrayIndexOutOfBoundsException ex) {
        //     System.out.println("caught specific");
        // }
    }
}
```

Attempting to place the `RuntimeException` catch block before `ArrayIndexOutOfBoundsException` will result in a compiler error: "exception ArrayIndexOutOfBoundsException has already been caught" (or similar), because the superclass catch would handle the subclass already.

---

# 13) Constructor Failure

**Question:**
Write a program that shows a constructor passing information about constructor failure to an exception handler. Define class `SomeClass`, which throws an `Exception` in the constructor. Your program should try to create an object of type `SomeClass` and catch the exception that’s thrown from the constructor.

---

**Solution:**

```java
// ConstructorFailureDemo.java
class SomeClass {
    public SomeClass() throws Exception {
        throw new Exception("Constructor failed: resource not initialized");
    }
}

public class ConstructorFailureDemo {
    public static void main(String[] args) {
        try {
            SomeClass obj = new SomeClass();
        } catch (Exception e) {
            System.out.println("Caught exception from constructor: " + e.getMessage());
        }
    }
}
```

**Sample Output:**

```
Caught exception from constructor: Constructor failed: resource not initialized
```

---

# 14) Rethrowing Exceptions

**Question:**
Write a program that illustrates rethrowing an exception. Define methods `someMethod` and `someMethod2`. Method `someMethod2` should initially throw an exception. Method `someMethod` should call `someMethod2`, catch the exception and rethrow it. Call `someMethod` from `main`, and catch the rethrown exception. Print the stack trace of this exception.

---

**Solution:**

```java
// RethrowDemo.java
public class RethrowDemo {
    public static void someMethod2() throws Exception {
        throw new Exception("Original exception in someMethod2");
    }

    public static void someMethod() throws Exception {
        try {
            someMethod2();
        } catch (Exception e) {
            System.out.println("someMethod caught and will rethrow: " + e.getMessage());
            throw e; // rethrow
        }
    }

    public static void main(String[] args) {
        try {
            someMethod();
        } catch (Exception e) {
            System.out.println("main caught rethrown exception:");
            e.printStackTrace();
        }
    }
}
```

**Sample Output (stack trace truncated):**

```
someMethod caught and will rethrow: Original exception in someMethod2
main caught rethrown exception:
java.lang.Exception: Original exception in someMethod2
	at RethrowDemo.someMethod2(RethrowDemo.java:3)
	at RethrowDemo.someMethod(RethrowDemo.java:9)
	at RethrowDemo.main(RethrowDemo.java:16)
```

---

# 15) Catching Exceptions Using Outer Scopes & Duplicate Detection

**Question:**
Write a program showing that a method with its own try block does not have to catch every possible error generated within the try. Some exceptions can slip through to, and be handled in, other scopes.

Also: write a Java program that reads a list of integers from the user and throws an exception if any numbers are duplicates.

**Sample Output:**

```
Enter integers (enter a non-integer to stop):
Enter a number: 10
Enter a number: 20
Enter a number: 30
Enter a number: 20
Duplicate number found: 20
```

---

**Solution:**

```java
// DuplicateDetector.java
import java.util.HashSet;
import java.util.Scanner;

class DuplicateFoundException extends Exception {
    public DuplicateFoundException(int value) {
        super("Duplicate number found: " + value);
    }
}

public class DuplicateDetector {
    // This method demonstrates an internal try that does not catch DuplicateFoundException
    public static void readNumbersAndDetectDuplicates() throws DuplicateFoundException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integers (enter a non-integer to stop):");
        HashSet<Integer> seen = new HashSet<>();

        while (true) {
            System.out.print("Enter a number: ");
            try {
                int n = sc.nextInt();
                if (!seen.add(n)) {
                    sc.close();
                    throw new DuplicateFoundException(n); // not caught here
                }
            } catch (java.util.InputMismatchException ime) {
                // non-integer entered -> stop reading
                sc.next();
                break;
            }
        }
        sc.close();
    }

    public static void main(String[] args) {
        try {
            readNumbersAndDetectDuplicates();
        } catch (DuplicateFoundException dfe) {
            System.out.println(dfe.getMessage());
        }
    }
}
```

This shows a method (`readNumbersAndDetectDuplicates`) that contains its own try/catch for input mismatch, but intentionally allows the `DuplicateFoundException` to propagate to `main`, which handles it.

---
