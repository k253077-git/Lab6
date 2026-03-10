class ani{
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends ani {

    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends ani {

    void sound() {
        System.out.println("Cat meows");
    }
}

public class Animal {
    public static void main(String[] args) {

        // Animal references holding Dog and Cat objects
        ani a1 = new Dog();
        ani a2 = new Cat();

        // Calling sound()
        a1.sound();
        a2.sound();
    }
}