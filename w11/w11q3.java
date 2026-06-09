class University {
    String name;
    int ranking;

    University(String name, int ranking) {
        this.name = name;
        this.ranking = ranking;
    }
}

class Faculty extends University {
    Faculty(String name, int ranking) {
        super(name, ranking);
    }

    void Details() {
        System.out.println("Faculty Name: " + name);
        System.out.println("Faculty Ranking: " + ranking);
    }
}

class Department extends Faculty {
    String chairman;

    Department(String name, int ranking, String chairman) {
        super(name, ranking);
        this.chairman = chairman;
    }

    void Details() {
        System.out.println("Department Name: " + name);
        System.out.println("Department Chairman: " + chairman);
    }

    void Display() {
        Details(); // Call the Details() method of Department
        super.Details(); // Call the Details() method of Faculty (the parent class)
    }
}

public class w11q3 {
    public static void main(String[] args) {
        Department departmentObject = new Department("Computer Science", 1, "Dr. John Doe");
        departmentObject.Display();

        System.out.println("University Ranking: " + departmentObject.ranking);
    }
}

