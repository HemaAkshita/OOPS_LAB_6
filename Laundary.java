import java.util.Scanner;

class WashingMachine
{
    double capacity;
    double power;

    Scanner scanner = new Scanner(System.in);
    
    WashingMachine(double capacity, double power)
    {
        this.capacity = capacity;
        this.power = power;
    }

    void switchOn()
    {
        System.out.println("Washing Machine swithing on...");
    }

    int acceptClothes(int noOfClothes)
    {
        System.out.println("washing..." + noOfClothes + " clothes");
        return noOfClothes;
    }

    void acceptDetergent()
    {
        System.out.println("Please pour the detergent...(y/n)");
        char detergent = scanner.next().charAt(0);
        if (detergent == 'y' || detergent == 'Y')
        {
            System.out.println("Detergent accepted...");
            switchOff();
        }
        else
        {
            System.out.println("Please pour the detergent to start the washing machine...");
            acceptDetergent();
        }

    }
    
    void switchOff()
    {
        System.out.println("Washing done ..\nWashing Machine swithing off...");
    }
}

class Laundary
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the capacity and power of the washing machine respectively: ");
        double capacity = scanner.nextDouble();
        double power = scanner.nextDouble();

        WashingMachine WM1 = new WashingMachine(capacity, power);
        WM1.switchOn();
        System.out.println("Enter the number of clothes to be washed: ");
        int noOfClothes = scanner.nextInt();
        WM1.acceptClothes(noOfClothes);
        WM1.acceptDetergent();



    }
    

}