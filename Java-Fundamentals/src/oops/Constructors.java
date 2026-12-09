package oops;

// =====================================================================
// TOPIC 5: JAVA CONSTRUCTORS
// - A constructor is a special block of code that shares the exact name of the class and has no return type (not
//even void ).
// - A constructor is a special method used to initialize objects.
// - It is called automatically the moment an object is created with 'new'.
// - It can be overloaded to provide multiple ways to initialize an object.
// - If you don't write a constructor, Java automatically provides a default no-arg constructor.
//
// - Rules:
//   1. Constructor name MUST match the exact class name.
//   2. It CANNOT have a return type (not even 'void').
//   3. All classes have a default no-arg constructor if you don't write one.
//      (If you define a parameterized constructor, Java stops generating
//      the default no-arg constructor unless you write it yourself.)
// - Constructor Overloading: Constructor overloading means creating multiple constructors in the same class with different parameter lists.
// =====================================================================

public class Constructors {

    static class Car {
        int modelYear;
        String modelName;

        // 1. Default Constructor Automatically injected by the Java compiler only if no constructors are defined in the class.
        // Once you write any custom constructor, Java stops generating the default one.
        // Default values: int → 0 , double → 0.0 , boolean → false , String -> null , objects → null .

        // 2. No-argument constructor (sets default initial values)
        // Explicitly written by the developer with zero parameters ( ClassName() ) to enforce custom baseline defaults across new objects.
        public Car() {
            modelYear = 2025;
            modelName = "Standard Edition";
        }

        // 3. Parameterized constructor (initializes attributes dynamically)
        // Accepts arguments to initialize an object with caller-supplied values at creation.
        // Defining multiple constructors with distinct parameter signatures is Constructor Overloading.
        public Car(int year, String name) {
            modelYear = year;
            modelName = name;
        }

        public void displayInfo() {
            IO.println("Car Model Year: " + modelYear);
            IO.println("Car Model Name: " + modelName);
        }
    }

    // Constructor Overloading Example: Student class with multiple constructors
    static class Student {
        String name;
        int age;

        // No-argument constructor
        public Student() {
            name = "Unknown";
            age = 0;
        }

        // Constructor with one parameter
        public Student(String name) {
            this.name = name;
            age = 0;
        }

        // Constructor with two parameters
        public Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // Display the student's details
        public void displayDetails() {
            IO.println("Name: " + name);
            IO.println("Age: " + age);
            IO.println();
        }
    }

    void main() {
        // Calls the no-arg constructor
        Car defaultCar = new Car();
        defaultCar.displayInfo();

        // Calls the parameterized constructor
        Car customCar = new Car(1969, "Mustang");
        customCar.displayInfo();

        IO.println("=====================================");

        Student student1 = new Student(); // Calls no-arg constructor
        student1.displayDetails();
        Student student2 = new Student("Alice"); // Calls constructor with one parameter
        student2.displayDetails();
        Student student3 = new Student("Bob", 20); // Calls constructor with two parameters
        student3.displayDetails();
    }
}

// SUMMARY:
// - Constructors initialize object attributes at creation time.
// - Exact same name as the class, zero return type.
// - Overload constructors to support different ways of building an object.
