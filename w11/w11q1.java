class ObjectOriented {
    void abstraction() {
        System.out.println("This is the abstraction method in the ObjectOriented class.");
    }

    void polymorphism() {
        System.out.println("This is the polymorphism method in the ObjectOriented class.");
    }

    void inheritance() {
        System.out.println("This is the inheritance method in the ObjectOriented class.");
    }
}

class JavaLanguage extends ObjectOriented {
    void persistence() {
        System.out.println("This is the persistence method in the JavaLanguage class.");
    }

    void interfaces() {
        System.out.println("This is the interfaces method in the JavaLanguage class.");
    }
}

public class w11q1 {
    public static void main(String[] args) {
        JavaLanguage javaObject = new JavaLanguage();

        // Accessing methods of the JavaLanguage class
        javaObject.persistence();
        javaObject.interfaces();

        // Accessing methods of the parent ObjectOriented class
        javaObject.abstraction();
        javaObject.polymorphism();
        javaObject.inheritance();
    }
}
