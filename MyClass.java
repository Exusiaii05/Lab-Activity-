public class MyClass {
    public static void main(String[] args) {
        System.out.println("PET SERVICE MANAGEMENT SYSTEM\n");

        // Dog object
        Dog dog1 = new Dog("Bantay", 5, "Juan Dela Cruz", "Golden Retriever");
        dog1.displayInfo();
        dog1.makeSound();
        dog1.guardHouse();

        System.out.println();

        // Cat object
        Cat cat1 = new Cat("Mingming", 2, "Maria Santos", "White");
        cat1.displayInfo();
        cat1.makeSound();
        cat1.climb();

        System.out.println();

        // Bird object
        Bird bird1 = new Bird("Tweety", 1, "Carlo Reyes", 25.5);
        bird1.displayInfo();
        bird1.makeSound();
        bird1.fly();

        System.out.println();

        // Testing invalid age
        System.out.println("Testing Invalid Age:");
        Dog dog2 = new Dog("Shadow", 4, "Ana Cruz", "Labrador");
        dog2.displayInfo();

        System.out.println();

        // Additional Challenge: Fish
        Fish fish1 = new Fish("Nemo", 1, "Liza Flores", "Saltwater");
        fish1.displayInfo();
        fish1.makeSound();
        fish1.swim();
    }
}

// Parent Class
class Pet {
    private String name;
    private int age;
    private String ownerName;

    public Pet(String name, int age, String ownerName) {
        this.name = name;
        setAge(age); // validation
        this.ownerName = ownerName;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getOwnerName() { return ownerName; }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Invalid age. Age has been set to 0.");
            this.age = 0;
        } else {
            this.age = age;
        }
    }

    public void displayInfo() {
        System.out.println("Pet Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Owner: " + ownerName);
    }

    public void makeSound() {
        System.out.println("This pet makes a sound.");
    }
}

// Dog Class
class Dog extends Pet {
    private String breed;

    public Dog(String name, int age, String ownerName, String breed) {
        super(name, age, ownerName);
        this.breed = breed;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Breed: " + breed);
    }

    @Override
    public void makeSound() {
        System.out.println("Sound: Arf Arf!");
    }

    public void guardHouse() {
        System.out.println(getName() + " is guarding the house.");
    }
}

// Cat Class
class Cat extends Pet {
    private String color;

    public Cat(String name, int age, String ownerName, String color) {
        super(name, age, ownerName);
        this.color = color;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Color: " + color);
    }

    @Override
    public void makeSound() {
        System.out.println("Sound: Meow!");
    }

    public void climb() {
        System.out.println(getName() + " is climbing the curtain.");
    }
}

// Bird Class
class Bird extends Pet {
    private double wingSpan;

    public Bird(String name, int age, String ownerName, double wingSpan) {
        super(name, age, ownerName);
        this.wingSpan = wingSpan;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Wing Span: " + wingSpan + " cm");
    }

    @Override
    public void makeSound() {
        System.out.println("Sound: Chirp Chirp!");
    }

    public void fly() {
        System.out.println(getName() + " is flying.");
    }
}

// Additional Challenge: Fish Class
class Fish extends Pet {
    private String type;

    public Fish(String name, int age, String ownerName, String type) {
        super(name, age, ownerName);
        this.type = type;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: " + type);
    }

    @Override
    public void makeSound() {
        System.out.println("Sound: Blub Blub!");
    }

    public void swim() {
        System.out.println(getName() + " is swimming gracefully.");
    }
}
