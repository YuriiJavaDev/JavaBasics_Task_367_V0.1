## Introduction to Lambda Expressions.

### 1. Introduction

In short: A lambda expression is a way to quickly create an implementation of a functional interface on the fly, without declaring a separate class or anonymous class. It's like a mini-method without a name that can be passed as an argument or stored in a variable.

Java was a "classic" OOP language for a long time. If you wanted to convey a piece of behavior, for example, what to do when a button was pressed, you had to write anonymous classes:

```java
button.setOnClickListener(new OnClickListener() {
    @Override
    public void onClick() {
        System.out.println("Button pressed!");
    }
});
```

Lambda magic arrived with Java 8:

```java
button.setOnClickListener(() -> System.out.println("Button pressed!"));
```

Where **() ->** **System.out.println**(**"Button pressed!"**) is a lambda expression.

**Formally:** a lambda expression is a compact notation for the implementation of a single abstract method of a functional interface.

**Why is this important?**

- Pass behavior as a value (for example, what to do with each element of a list).
- Write compact and readable code.
- Use modern Java APIs: Stream API, event handling, asynchronous tasks, and much more.

### 2. Lambda Expression Syntax

#### General Form

```java
(parameters) -> expression
// or
(parameters) -> { code block }
```

#### Examples for Different Interfaces

**1. Without parameters (e.g., Runnable):**

```java
Runnable r = () -> System.out.println("Hello, lambda!");
r.run();
```

- 🧠 What is `Runnable`

`Runnable` is a **functional interface** in Java:

```java
public interface Runnable {
    void run();
}
```

👉 It has **one method** → so lambda can be used

---

**💡 Why lambda is appropriate here**

We write:

```java
Runnable r = () -> System.out.println("Hello, lambda!");
```

This is equivalent to:

```java
Runnable r = new Runnable() {
    @Override
    public void run() {
        System.out.println("Hello, lambda!");
    }
};
```

👉 lambda = shorthand for interface implementation

---

**⚙️ What this code does**

```java
Runnable r = () -> System.out.println("Hello, lambda!");
r.run();
```

Step by step:

1. An `r` object is created, which implements `Runnable`
2. Inside it, the `run()` method contains:

```java
    System.out.println("Hello, lambda!");
```

3. When we call:

```java
    r.run();
```

👉 this code is called

**2. One parameter (e.g., Consumer):**

```java
    Consumer<String> printer = s -> System.out.println("You passed: " + s);
    printer.accept("Java");
```

- 🧠 What is `Consumer<String>`

```java
Consumer<String>
```

👉 this is a **functional interface from Java**

It looks something like this:

```java
public interface Consumer<T> {
    void accept(T t);
}
```

---

**💡 What does this mean**

`Consumer<String>` =

👉 “an object that takes a string and does something with it, but returns nothing”

---

```java
    Consumer<String> printer = s -> System.out.println("You passed: " + s);
```

This means:

👉 a `printer` object is created

👉 which implements the method:

```java
    accept(String s)
```

👉 and inside it, the following is executed:

```java
    System.out.println("You passed: " + s);
```

---

🚀 Call

```java
    printer.accept("Java");
```

👉 What happens:

1. `accept("Java")` is called
2. `s = "Java"`
3. The lambda is executed:

```java
    System.out.println("You passed: Java");
```

**🚀 Why is this even necessary**

**1. Passing behavior to methods**

```java
public static void process(Consumer<String> action) {
    action.accept("Hello");
}
```

Now we can change the behavior:

```java
    process(s -> System.out.println(s));
    process(s -> System.out.println(s.toUpperCase()));
    process(s -> System.out.println("!!! " + s));
```

👉 One method - many different logics

1. **Used in the Stream API (very important)**

```java
    list.forEach(s -> System.out.println(s));
```

👉 Inside `forEach`, `Consumer` is already expected

---

If there is only one parameter and its type can be inferred, the parentheses can be omitted.

The **String** type is the type of the variable (**s**) we pass there.

**3. Multiple parameters (e.g., Comparator):**

```java
    Comparator<Integer> cmp = (a, b) -> a - b;
    System.out.println(cmp.compare(10, 5)); // 5
```

The **Integer** type is the type of the variables (**a, b**) we pass in.

**4. Multi-line body (curly braces and return are required if there is an explicit return):**

```java
Function<Integer, Integer> square = x -> {
    int result = x * x;
    return result;
};
    System.out.println(square.apply(6)); // 36
```

The first **Integer** is the type of the function result, the second **Integer** is the type of the parameter.

#### Abbreviations and Conciseness

- If the body is a single expression, parentheses and **return** can be omitted.
- If there are no parameters, write empty parentheses: **() ->** ...
- If there is one parameter, no parentheses are required: **x** **->** ...
- If there is more than one parameter, parentheses are required: **(a, b) ->** ...

#### Summary Table

Let's see how the same idea is expressed using a lambda and an anonymous class:

| **Interface** | **Lambda Expression (Example)** | **Anonymous Class Equivalent** |
| --- | --- | --- |
| `Runnable` | `() -> System.out.println("Hi")` | `new Runnable() { public void run() { System.out.println("Hi"); } }` |
| `Consumer<String>` | `s -> System.out.println(s)` | `new Consumer<String>() { public void accept(String s) { System.out.println(s); } }` |
| `Comparator<Integer>` | `(a, b) -> a - b` | `new Comparator<Integer>() { public int compare(Integer a, Integer b) { return a - b; } }` |
- **🧠 Why an "interface with one method"**

Because Java can't pass functions directly (like JS or Python).

👉 So they created a workaround:

> interface with one method = "function"

**⚙️ Functional Interfaces in Java**

| Interface | Input | Output | Method | What it does | Example of use |
| --- | --- | --- | --- | --- | --- |
| `Consumer<T>` | T | void | `accept(T t)` | accepts a value and does something | printing, logging |
| `Supplier<T>` | nothing | T | `get()` | “supplies” a value | generation, lazy loading |
| `Function<T, R>` | T | R | `apply(T t)` | converts a value | map to a Stream |
| `Predicate<T>` | T | boolean | `test(T t)` | tests a condition | filter on a Stream |

- `Stream`

`Stream` in Java is a **tool for processing collections “step by step” in a functional style**.

👉 A Stream is **not a data structure**, but a **data processing stream**.

**Stream (functional style)**

```java
    list.stream()
    .filter(s ->s.length()>4)
    .forEach(System.out::println);
```

---

**⚙️ How it works**

A Stream is a **chain of operations**:

1. get data
2. process
3. get result
- **🔥 Special functional interfaces**

| Interface | Input | Output | Method | What it does | When used |
| --- | --- | --- | --- | --- | --- |
| `Comparator<T>` | T, T | int | `compare(T a, T b)` | compares two objects | sorting, TreeSet/TreeMap |
| `Runnable` | nothing | void | `run()` | performs an action | streams, tasks |
| `Callable<V>` | nothing | V | `call()` | executes a task and returns a result + exception | ThreadExecutor, async tasks |
- **🧠 How to remember this**

**💡 Basic (Stream logic):**

- Consumer → do something
- Supplier → provide a value
- Function → transform
- Predicate → check

---

**💡 Special (system logic):**

- Comparator → compare two objects
- Runnable → simply run code
- Callable → run code and get a result

---

#### Example with a custom interface

Let's say we have a functional interface:

```java
@FunctionalInterface
interface Operation {
    int apply(int a, int b);
}
```

`@FunctionalInterface` is an annotation that tells the compiler**: "This interface must be functional** (exactly one abstract method)**"**.

Previously implemented like this:

```java
Operation sum = new Operation() {
    @Override
    public void apply(int a, int b) {
        return a + b;
    }
};
```

Now – modern:

```java
    Operation sum = (a, b) -> a + b;
    System.out.println(sum.apply(3, 5)); // 8
```

#### Examples for standard interfaces

**Runnable:**

```java
    Runnable hello = () -> System.out.println("Hello from thread!");
    new Thread(hello).start();
```

**Comparator:**

```java
    List<String> list = Arrays.asList("apple", "banana", "kiwi");
    list.sort((a, b) -> a.length() - b.length());
    System.out.println(list);
```

Passing a **Comparator via a lambda** to compare two strings by length.

**Function:**

```java
    Function<String, Integer> parse = s -> Integer.parseInt(s);
    System.out.println(parse.apply("123")); // 123
```

### 3. Scope and Variable Capture

#### Variables from the Enclosing Context (Effectively Final)

Lambda expressions can use variables from the enclosing method. However, there is a rule: such variables must be **effectively final**—that is, either explicitly declared as **final** or simply not modified after initialization.

**Example:**

```java
    String prefix = "Result: ";
    Function<Integer, String> f = x -> prefix + (x * 2);
    // prefix is "frozen" here—it cannot be changed after this.
    System.out.println(f.apply(5)); // Result: 10
```

If you try to change **prefix** after it has been used in a lambda, the compiler will generate an error.

### ❌ not allowed

```java
    String prefix = "Result: ";
    
    Function<Integer, String> f = x -> prefix + x;
    
    prefix = "New value"; // ❌ error
```

👉 The compiler will say:

> Variable used in lambda expression must be final or effectively final

**Why is that?**

A lambda expression can be called after the method where the variable was declared has returned. To avoid "magic" bugs, Java only allows immutable variables.

#### Difference from anonymous classes

The same rule applies to anonymous classes: variables from an outer method must be final/effectively final. However, there are some subtleties regarding scope: within an anonymous class, **this** refers to the anonymous class itself, while in a lambda, it refers to the outer class.

```java
public class Demo {
    public void test() {
        //a new separate class object is created
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println(this); // Outputs: Demo$1 (anonymous class)
                //this -> "current anonymous class object". Demo$1 is the inner generated class
            }
        };
        
        //there is NO new class here
        Runnable r2 = () -> System.out.println(this); // Outputs: Demo (outer class)
        //this -> "outer class object (Demo)"
        
        r1.run();
        r2.run();
    }
}
```

#### Lambdas and Class Fields

A lambda expression can access fields of an outer class without restrictions:

```java
public class Counter {
    private int base = 10;
    
    public void printSum(int x) {
        Function<Integer, Integer> sum = y -> base + y + x;
        System.out.println(sum.apply(5));
    }
}
```

Here, **base** can be changed (it's a class field).

**x** must be effectively final.

### 4. Practice: Writing Several Lambda Expressions

#### Example: String Conversion Function

```java
    Function<String, String> capitalize = s -> s.toUpperCase();
    System.out.println(capitalize.apply("java")); // JAVA
```

#### Example: Custom Functional Interface

```java
@FunctionalInterface
interface StringTransformer {
    String transform(String s);
}

    StringTransformer exclaim = s -> s + "!";
    System.out.println(exclaim.transform("Hello")); // Hello!
```

### 5. Common Mistakes When Working with Lambda Expressions

**Error #1: Attempting to modify a variable captured by a lambda.**

This code won't compile—the variable must be effectively final:

```java
    int sum = 0;
    List<Integer> numbers = Arrays.asList(1, 2, 3);
    numbers.forEach(n -> sum += n); // Error: sum is not final!
```

If you need to accumulate values, use an array or wrapper object.

**Error #2: Confusion with the scope of this.**

Within a lambda expression, **this** refers to the outer class, not the lambda (unlike an anonymous class).

**Error #3: Forgotten curly braces and return in a multi-line lambda expression.**

If the lambda body is not a single expression, braces and **return** are required:

```java
Function<Integer, Integer> square = x -> {
    int y = x * x;
    return y;
};
```

**Error #4: Incorrect lambda expression type definition.**

A lambda expression always implements a functional interface. You can't simply write:

```java
var f = x -> x + 1; // Error! The interface type is unknown.
```

You must explicitly specify the type:

```java
Function<Integer, Integer> f = x -> x + 1;
```

---

💡**Task#0_1**

Create a lambda:

**🔹 `printHello`**

It should:

- take no parameters
- print a string:

```
Hello, Lambda!
```

👉 Use `Runnable`

---

💡**Task#0_2**

Create a lambda:

**🔹 `doubleNumber`**

It should:

- accept an `Integer`
- return double its value

#### Example:

```
5 → 10
```

👉 Use `Function<Integer, Integer>`

---

💡 **Task#0_3**

There is a list of numbers:

```java
List<Integer>nums = Arrays.asList(5,1,10,3,2);
```

Sort the list:

- descending

👉 use lambda in `Comparator`

---

💡 **Task#0_4**

🔹 Create an interface:

```java
@FunctionalInterface
interface StringProcessor {
String process(String s);
}
```

In `main`:

1. create a lambda that:
- reverses a string
- example: `"java" → "avaj"`
2. apply to the string `"hello"`

---
