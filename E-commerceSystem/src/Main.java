//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Scanner scanner = new Scanner(System.in);
    Product[] products = {
            new Book ("book1",100),
            new Book ("book2",200),
            new Book ("book3",300),
            new Phone("iPhone1",199),
            new Phone("iPhone2",299),
            new Phone("iPhone3",399)
    };
    CashPayment cashPayment = new CashPayment();
    CardPayment cardPayment = new CardPayment();
boolean runing = true;
    while (runing){
        System.out.println("1-Show all products ");
        System.out.println("2-buy");
        System.out.println("3-Exit ");

        int choice = scanner.nextInt();
        if (choice<1 || choice> 3){
            throw new IllegalArgumentException("invalid choice");
        }
        scanner.nextLine();
        switch (choice){
            case 1:
               for (Product item : products) {

                   System.out.println("-"+item.getDetails());

               }

            break;

            case 2:
                System.out.println("what you want from the product");
                String proudct = scanner.nextLine();

                    for (Product item : products) {
                        if (proudct.equalsIgnoreCase(item.getName())) {
                            System.out.println("how you want pay ?");
                            System.out.println("1-Card");
                            System.out.println("2-Cash ");
                            int payMethod = scanner.nextInt();
                            switch (payMethod) {
                                case 1:
                                    cardPayment.pay(item.getPrice());
                                    runing = false;
                                    break;
                                case 2:
                                    cashPayment.pay(item.getPrice());
                                    runing = false;
                                    break;

                            }
                        }
                        else if (!proudct.equalsIgnoreCase(item.getName())){
                                System.out.println("product not found");
                            }

                    }
            break;

            case 3:
                runing = false;
                break;

        }


    }
}
