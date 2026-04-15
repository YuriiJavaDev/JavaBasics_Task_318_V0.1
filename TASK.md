### Your corporate HR system (from the previous task) is evolving, and new specialists have joined your company.

#### - Add a new Tester class to the existing Employee, Manager, and Developer classes. It should also inherit from Employee and override the work() method so that it displays "Tester is searching for bugs."

#### - In the main method, update your "team." Create an array of type Employee again. This time, add Manager, Developer, and the new Tester objects to it. Loop through the array and call work() for each employee. Your program should demonstrate that the system easily adapts to new roles, correctly displaying the tasks of each: manager, developer, and tester.

```java
public class HRSystemEvolutionLauncher {
    public static void main(String[] args) {
        // Create an array of references of the base Employee type
        Employee[] team = {
            new Manager(),
            new Developer(),
            new Tester() // new employee type
        };
    
        // Polymorphic call: each array element has its own version of work() called
        for (Employee e : team) {
            e.work();
        }
    }
}
```
