void main(String[] args) {
    Dog milu = new Dog("Milu", 3);
    milu.say();

    Dog lily = new Dog("Lily", 4);
    lily.say();
    lily.move();

    BankAccount abc = new BankAccount(500, 500);
//    abc.balance = -100;
    abc.withdraw(100);
    abc.checkBalance();

    Integer i = 1;
    System.out.println(i);
    char[] a = {'1', '2', '3'};
    BigDecimal bd = new BigDecimal(new char[]{'1','2','3'});
    System.out.println(bd.toString());

    do {
        System.out.println("Please enter a number between 1 and 100");
        i++;
    }while (i <= 100);
}