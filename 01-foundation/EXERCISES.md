# Part 1: The Foundation - Exercises

## Concepts Covered
- Class structure and `main` method
- Variables and data types (`int`, `double`, `boolean`, `String`)
- `System.out.println()` for output
- `Scanner` for input
- Sequential execution (top to bottom)

---

## Exercise 1: Personal Info Card
**Difficulty: Easy**

Create a program called `InfoCard.java` that:
1. Declares variables for your first name, last name, age, and height (in meters)
2. Prints them in a nice format like:
```
=== Personal Info Card ===
Name: John Doe
Age: 25
Height: 1.80m
```

**Hint:** Use `String` for names, `int` for age, `double` for height.

---

## Exercise 2: Temperature Converter
**Difficulty: Easy**

Create a program called `TempConverter.java` that:
1. Asks the user to enter a temperature in Celsius (use `Scanner`)
2. Converts it to Fahrenheit using the formula: `F = C * 9.0 / 5.0 + 32`
3. Prints the result

**Example:**
```
Enter temperature in Celsius: 100
100°C = 212.0°F
```

**Hint:** Use `double` for the temperatures since the result can have decimals.

---

## Exercise 3: Swap Two Variables
**Difficulty: Medium**

Create a program called `SwapValues.java` that:
1. Declares two `int` variables: `a = 10` and `b = 20`
2. Swaps their values (a becomes 20, b becomes 10) **without hardcoding**
3. Prints the values before and after the swap

**Expected output:**
```
Before: a = 10, b = 20
After:  a = 20, b = 10
```

**Hint:** You'll need a third temporary variable to hold one value during the swap.

---

## Exercise 4: Days Alive Calculator
**Difficulty: Medium**

Create a program called `DaysAlive.java` that:
1. Asks the user for their birth year
2. Calculates their approximate age
3. Estimates how many days they've been alive (age * 365)
4. Estimates how many hours they've been alive (days * 24)
5. Prints all the results

**Example:**
```
Enter your birth year: 2000
You are approximately 26 years old.
That's about 9490 days!
Or about 227760 hours!
```

---

## Exercise 5: Debug This Code!
**Difficulty: Medium**

The following code has **4 errors**. Find and fix them all. Create a file called `DebugMe.java`:

```java
public class DebugMe {
    public static void main(String[] args) {
        int price = 19.99;
        String name = 'Java';
        System.out.println("Product: " + name)
        System.out.println("Price: " + pricee);
    }
}
```

**Hint:** Read the "Common Mistakes" section in Foundation.java.

---

## Exercise 6: Receipt Printer
**Difficulty: Hard**

Create a program called `Receipt.java` that:
1. Asks the user for 3 item names and their prices
2. Calculates the total
3. Calculates a 15% tip
4. Prints a formatted receipt

**Expected output:**
```
Enter item 1 name: Burger
Enter item 1 price: 12.50
Enter item 2 name: Fries
Enter item 2 price: 5.00
Enter item 3 name: Drink
Enter item 3 price: 3.50

======= RECEIPT =======
Burger:     $12.5
Fries:      $5.0
Drink:      $3.5
-----------------------
Subtotal:   $21.0
Tip (15%):  $3.15
Total:      $24.15
=======================
```

**Hint:** Use `scanner.nextLine()` for names and `scanner.nextDouble()` for prices. Be careful with mixing `nextLine()` and `nextDouble()` — you may need an extra `scanner.nextLine()` after each `nextDouble()` to consume the leftover newline.
