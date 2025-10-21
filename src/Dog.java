public class Dog extends Animal {
    int age;

    Dog(String name,int age){
        super.name = name;
        this.age=age;
    }

    public void say(){
        System.out.println(super.name + " say: It's " + age + " years old.");
    }

    @Override
    public void move() {
        System.out.println(super.name + " is running");
    }
}
