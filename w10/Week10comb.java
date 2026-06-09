class Person {
    private String name;
    private String phone;

    public Person(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    class Address {
        private String houseNo;
        private String street;
        private String city;
        private String state;

        public Address(String houseNo, String street, String city, String state) {
            this.houseNo = houseNo;
            this.street = street;
            this.city = city;
            this.state = state;
        }

        public void displayAddr() {
            System.out.println("Address: ");
            System.out.println("House No: " + houseNo);
            System.out.println("Street: " + street);
            System.out.println("City: " + city);
            System.out.println("State: " + state);
        }
    }

    class DateOfBirth {
        private int day;
        private int month;
        private int year;

        public DateOfBirth(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        public void displayDOB() {
            System.out.println("Date of Birth: ");
            System.out.println("Day: " + day);
            System.out.println("Month: " + month);
            System.out.println("Year: " + year);
        }
    }

    public void display() {
        System.out.println("Name: " + name);
        Address address = new Address("123", "Main Street", "Cityville", "Stateville");
        address.displayAddr();
        DateOfBirth dob = new DateOfBirth(1, 1, 1990);
        dob.displayDOB();
    }
}

class Edible {
    static class Fruit {
        static void fruitDetails() {
            System.out.println("This is a fruit.");
        }

        void fruitPackaging() {
            System.out.println("Packaging fruit...");
        }
    }

    static class Vegetable {
        static void vegetableDetails() {
            System.out.println("This is a vegetable.");
        }

        void vegetablePackaging() {
            System.out.println("Packaging vegetable...");
        }
    }
}

public class Week10comb {
    public static void main(String[] args) {
    
        Person person = new Person("John Doe", "123-456-7890");
        person.display();

      
        Edible.Fruit.fruitDetails();
        Edible.Fruit fruit = new Edible.Fruit();
        fruit.fruitPackaging();

        Edible.Vegetable.vegetableDetails();
        Edible.Vegetable vegetable = new Edible.Vegetable();
        vegetable.vegetablePackaging();
    }
}
