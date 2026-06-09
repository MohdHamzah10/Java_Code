interface ObjectOriented {
    void abstraction();
    void polymorphism();
    void inheritance();
}

class JavaLanguage implements ObjectOriented {
    public void abstraction() {
        System.out.println("This is the abstraction method in the JavaLanguage class.");
    }

    public void polymorphism() {
        System.out.println("This is the polymorphism method in the JavaLanguage class.");
    }

    public void inheritance() {
        System.out.println("This is the inheritance method in the JavaLanguage class.");
    }

    void persistence() {
        System.out.println("This is the persistence method in the JavaLanguage class.");
    }

    void interfaces() {
        System.out.println("This is the interfaces method in the JavaLanguage class.");
    }
}

class CPlusPlus implements ObjectOriented {
    public void abstraction() {
        System.out.println("This is the abstraction method in the CPlusPlus class.");
    }

    public void polymorphism() {
        System.out.println("This is the polymorphism method in the CPlusPlus class.");
    }

    public void inheritance() {
        System.out.println("This is the inheritance method in the CPlusPlus class.");
    }

    void template() {
        System.out.println("This is the template method in the CPlusPlus class.");
    }

    void friendFunction() {
        System.out.println("This is the friendFunction method in the CPlusPlus class.");
    }
}

public class w11q2 {
    public static void main(String[] args) {
        CPlusPlus cppObject = new CPlusPlus();

        // Accessing methods of the CPlusPlus class
        cppObject.template();
        cppObject.friendFunction();

        // Accessing methods of the parent ObjectOriented class
        cppObject.abstraction();
        cppObject.polymorphism();
        cppObject.inheritance();
    }
}
