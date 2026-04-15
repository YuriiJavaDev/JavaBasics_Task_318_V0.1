## Using polymorphism in practice.

### 1. Polymorphism in Collections: Why Do We Need It?

Let's start with the question: "Why do we need polymorphism in real-world programs?"

Imagine a zoo. You have a base class, Animal, and a bunch of descendants: Dog, Cat, Cow, Parrot, and even Platypus (for those who like exotic animals). Each of them can make a sound (makeSound()), but each one does it in its own way.

Instead of creating separate arrays for each animal, you declare an array or list of type Animal and put whatever you want in it:

```java
Animal[] animals = {
    new Dog(),
    new Cat(),
    new Cow(),
    new Parrot()
};
```

Now you can loop through this array and call **makeSound()** on each one:

```java
    for (Animal animal : animals) {
        animal.makeSound();
    }
```

**Magic!** Each object automatically knows what sound to make, so you don't need to write a bunch of if statements or **switch** statements.

**An Example with an Analogy**

It's as if you gave the command "Speak!" to a group of animals, and each one decided for itself what to do: a dog barks, a cat meows, and a cow moos. You don't specify who is who—you simply call the same method.

### 2. Practical Example: Employee Hierarchy

Let's make the example more realistic (and more relevant to a future job in IT). Let's imagine we have a company with different employees: managers, developers, testers. Each has a **work()** method, but it's implemented differently.

#### Base Class Declaration

```java
public class Employee {
    public void work() {
        System.out.println("The employee is working...");
    }
}
```

#### Subclasses

```java
public class Manager extends Employee {
    @Override
    public void work() {
        System.out.println("The manager is holding a meeting.");
    }
}

public class Developer extends Employee {
    @Override
    public void work() {
        System.out.println("The developer is writing code.");
    }
}

public class Tester extends Employee {
    @Override
    public void work() {
        System.out.println("The tester is looking for bugs.");
    }
}
```

#### Using a Base Type Array/List

```java
public class CompanyDemo {
    public static void main(String[] args) {
        Employee[] team = {
            new Manager(),
            new Developer(),
            new Tester(),
            new Developer()
        };
        
        for (Employee e : team) {
            e.work(); // The "correct" version of the method will be called for each object
        }
    }
}
```

**Execution Result:**

```java
The manager holds a meeting.
The developer writes code.
The tester finds bugs.
The developer writes code.
```

**What are the advantages?**

- You don't have to write a bunch of checks like "If this is a **Developer**, do this." - Adding a new employee (for example, **Designer**) is as simple as creating a new class and adding it to the array.
- The code that uses the employee array doesn't change at all!

### 3. Benefits of Polymorphism: Flexibility and Extensibility

Let's imagine your company has a new type of employee—**Designer**. All you need to do is create a new class:

```java
public class Designer extends Employee {
    @Override
    public void work() {
        System.out.println("The designer draws layouts.");
    }
}
```

Now you can add the designer to the team:

```java
Employee[] team = {
    new Manager(),
    new Developer(),
    new Tester(),
    new Designer()
};
```

**Voila!** The program immediately starts working correctly with the new employee type, without changing a single line of code that iterates through the array and calls **work()**.

This is **extensibility**: your code easily adapts to new object types.

### 4. Limitations of Polymorphism: The Downside

Unfortunately, any magic has its limitations (and a price, like in any RPG).

#### Only base class methods are available

When you work with a variable of type **Employee**, you can only call methods declared in the **Employee** class. If the **Developer** class has a special **writeCode()** method, you won't be able to call it directly:

```java
Employee e = new Developer();
// e.writeCode(); // Compilation error: no such method in Employee!
```

If you really want to call a specific method, you'll have to use a type cast. But this is a last resort. If you frequently cast types, it might be worth rethinking your class design—the base class or interface should contain the required method.

```java
    if (e instanceof Developer) {
        Developer dev = (Developer) e;
        dev.writeCode();
    }
```

But then you lose the versatility and elegance that were the goal. Therefore, try to design your base class so that it contains only the methods that all descendants actually need.

### 5. Practice: Implementing an Employee Hierarchy

Let's combine business with pleasure: let's write a simple application with several employee types and use polymorphism to handle them.

#### Step 1: Base Class and Subclasses

```java
// Employee.java
public class Employee {
    public void work() {
        System.out.println("The employee is working...");
    }
}

// Manager.java
public class Manager extends Employee {
    @Override
    public void work() {
        System.out.println("The manager is holding a meeting.");
    }
}

// Developer.java
public class Developer extends Employee {
    @Override
    public void work() {
        System.out.println("The developer is writing code.");
    }
}

// Tester.java
public class Tester extends Employee {
    @Override
    public void work() {
        System.out.println("The tester is looking for bugs.");
    }
}
```

#### Step 2: Main Class

```java
// CompanyDemo.java
public class CompanyDemo {
    public static void main(String[] args) {
        Employee[] team = {
            new Manager(),
            new Developer(),
            new Tester(),
            new Developer()
        };
        
        for (Employee e : team) {
            e.work();
        }
    }
}
```

#### Step 3: Add Extensibility

Let's say a month later the company hires a new employee – a designer. All you need is:

```java
public class Designer extends Employee {
    @Override
    public void work() {
        System.out.println("The designer is drawing mockups.");
    }
}
```

That's it, now we can add a designer to the team:

```java
Employee[] team = {
    new Manager(),
    new Developer(),
    new Tester(),
    new Designer()
};
```

#### Summary

The entire core code (**CompanyDemo**) remains unchanged! This is the power of polymorphism.

### 6. Common Mistakes When Using Polymorphism

**Error №1: Expecting access to specific methods through a base type reference.**

Very often, beginners try to call specific methods of a subclass through a variable of the superclass type. For example:

```java
Employee e = new Developer();
// e.writeCode(); // Error! No such method defined in Employee.
```

To call a specific method, you need to cast the type, but then you lose generality.

**Error №2: Not using the @Override annotation.**

If you forget the annotation, you can accidentally write a new method instead of overriding it (for example, by misspelling the name). Then polymorphism simply won't work, and the superclass version will be called.

**Error №3: Missing a Common Interface.**

If the base class doesn't contain the required method, polymorphism is impossible. For example, if **Employee** doesn't have a **work()** method, then looping through the employee array won't be able to call this method for all of them.

**Error №4: Violating the Open/Closed Principle.**

If adding a new employee type requires changing the code that iterates over the array/list, you're not using polymorphism properly.
