# Student Expense Manager

Java coursework: a command-line app for tracking a student's spending. Add standard or discounted expenses, list them, and see the total and the highest one.

Not deployed; it runs in a terminal.

![A sample session in the terminal: adding a textbook at 45 and a train ticket at 30 with 25% off, then listing both (the ticket comes to 22.5), the total spending of 67.5 and the highest expense, the textbook. Inputs are in green; the menu that repeats between actions is cut](docs/run.jpg)

## What it shows

- **Classes and inheritance:** `discountedexpense` extends `expense`.
- **Method overriding:** `getActualAmount()` and `getType()` give a discounted expense its own amount and label.
- **Polymorphism:** one `ArrayList<expense>` holds both kinds, and the totals loop treats them the same.

## Run it

```sh
javac *.java
java expensemanager
```
