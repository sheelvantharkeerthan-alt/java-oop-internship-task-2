class OverrideAnimal {
    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class OverrideDog extends OverrideAnimal {
    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}

public class OverridingExample {
    public static void main(String[] args) {
        OverrideAnimal animal = new OverrideDog();
        animal.sound();
    }
}
