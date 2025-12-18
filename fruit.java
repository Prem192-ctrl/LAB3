// Base class
class Fr {
    void show() {
        System.out.println("This is a Fruit");
    }
}

// Derived class 1
class Banana extends Fr {
    void show() {
        System.out.println("This is a Banana");
    }
}

// Derived class 2
class Cherry extends Fr {
    void show() {
        System.out.println("This is a Cherry");
    }
}

public class fruit {
    public static void main(String[] args) {

        Fr f = new Fr();
        Banana b = new Banana();
        Cherry c = new Cherry();

        f.show();   // Fruit's show()
        b.show();   // Banana's show()
        c.show();   // Cherry's show()
    }
}
