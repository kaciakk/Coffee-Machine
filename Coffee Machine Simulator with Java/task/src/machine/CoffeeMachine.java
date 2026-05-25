package machine;
import java.util.Scanner;

public class CoffeeMachine {
    private int money = 550;
    private int water = 400;
    private int milk = 540;
    private int coffeeBeans = 120;
    private int cups = 9;
    private boolean isWorking = true;
    private int cupsCounter = 0;

    public void printState(){
        System.out.printf("%d ml of water\n", water);
        System.out.printf("%d ml of milk\n", milk);
        System.out.printf("%d g of coffee beans\n", coffeeBeans);
        System.out.printf("%d disposable cups\n", cups);
        System.out.printf("%d of money\n", money);
        System.out.println();
}

    Coffee espresso = new Coffee(250, 0, 16, 4);
    Coffee latte = new Coffee(350, 75, 20, 7);
    Coffee cappuccino = new Coffee(200, 100, 12, 6);


    public void buy(String option){

        Coffee currentChoice;
        switch (option){
            case "1":
                currentChoice = espresso;
                break;
            case "2":
                currentChoice = latte;
                break;
            case "3":
                currentChoice = cappuccino;
                break;
            case "back":
                return;
            default:
                System.out.println("Wybierz poprawny numer");
                return;
        }
        boolean isWater = water < currentChoice.getWater();
        boolean isMilk = milk < currentChoice.getMilk();
        boolean isCoffeeBeans = coffeeBeans < currentChoice.getCoffeeBeans();
        boolean isCups = cups < 1;
        if(isWater)  {
            System.out.println("Sorry, not enough water!");
        }else if(isCoffeeBeans){
            System.out.println("Sorry, not enough coffee beans!");
        }else if(isMilk){
            System.out.println("Sorry, not enough milk!");
        }else if(isCups){
            System.out.println("Sorry, not enough cups!");
        } else {
        money += currentChoice.getPrice();
        water -= currentChoice.getWater();
        milk -= currentChoice.getMilk();
        coffeeBeans -= currentChoice.getCoffeeBeans();
        cups -= 1;
        cupsCounter += 1;
        System.out.println("I have enough resources, making you a coffee!");
    }
    }
    public void fill(Scanner scanner){
        System.out.println("Write how many ml of water you want to add:");
        int newWater = scanner.nextInt();
        water += newWater;
        System.out.println("Write how many ml of milk you want to add:");
        int newMilk = scanner.nextInt();
        milk += newMilk;
        System.out.println("Write how many grams of coffee beans you want to add:");
        int newCoffeeBeans = scanner.nextInt();
        coffeeBeans += newCoffeeBeans;
        System.out.println("Write how many disposable cups you want to add:");
        int newCups = scanner.nextInt();
        cups += newCups;

    }
    public void clean(){
        cupsCounter = 0;
        System.out.println("I have been cleaned!");
    }
    public void exit (){
        isWorking = false;
    }

    public void take(){
        System.out.printf("I gave you $%d\n", money);
        money = 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CoffeeMachine machine1 = new CoffeeMachine();

        while(machine1.isWorking){
            System.out.printf("Write action (buy, fill, take, clean, remaining, exit):\n");
            String action = scanner.nextLine();

        switch (action){
            case "buy":
                if(machine1.cupsCounter >= 10){
                    System.out.println("I need cleaning!");
                } else {
                    System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
                    String option = scanner.nextLine();
                    machine1.buy(option);
                }

                break;
            case "fill":
                machine1.fill(scanner);
                break;
            case "take":
                machine1.take();
                break;
            case "remaining":
                machine1.printState();
                break;
            case "clean":
                machine1.clean();
                break;
            case "exit":
                machine1.exit();
                break;
            default:
                System.out.println("WPROWADZ POPRAWNE POLECENIE");
        }

    }}

    class Coffee {
       private final int water;
       private final int milk;
       private final int coffeeBeans;
       private final int price;
        public Coffee(int water,int milk,int coffeeBeans, int price){
            this.water = water;
            this.milk = milk;
            this.coffeeBeans = coffeeBeans;
            this.price = price;
        }
        public int getWater(){
            return water;
        }
        public int getMilk(){
            return milk;
        }
        public int getCoffeeBeans(){
            return coffeeBeans;
        }
        public int getPrice(){
            return price;
        }
    }


}