public class CompostionObject {
    static void main() throws CloneNotSupportedException {
        Address address = new Address("1 le loi", "HCM");

        Student james = new Student("James Smith", address);
//        Student jane = new Student("Jane Smith", address);
        Student jane = (Student) james.clone();

        System.out.println("James Smith is " + james);
        System.out.println("Jane Smith is " + jane);

        james.address.address = "2 le loi";
        james.name = "James Smith";

        System.out.println(james.address);
        System.out.println(jane.address);

        System.out.println(james.name);
        System.out.println(jane.name);
        System.out.println(james.address.address);
        System.out.println(jane.address.address);
    }
}

class Student implements Cloneable {
    String name;
    Address address;

    Student(){}

    Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    @Override
    protected Student clone() throws CloneNotSupportedException {
        Student clone = (Student) super.clone();
        clone.address = new Address(this.address.address, this.address.city);
        return clone;
    }
}

class Address {
    String address;
    String city;

    Address() {}
    Address(String address, String city) {
        this.address = address;
        this.city = city;
    }
}
