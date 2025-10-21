void main(String[] args) {

    System.out.println(sum(1,2));
    printHello("Hello");
    System.out.println(printHello("Hello", "Tri"));
}

public int sum (int a, int b){
    return a+b;
}

public void printHello(String a){
    System.out.println(a);
}

public String printHello(String a,String b){
    return a+b;
}