
import java.util.Scanner;

abstract class Car
{
     String carName;

    Car(String carName) 
    {
        this.carName = carName;
    }

    public void displayCarName() 
    {
        System.out.println("Car Model: " + carName);
    }

    public abstract void avg();
    public abstract void mode();
}

class Maruti extends Car
{

    Maruti(String carName) 
    {
       super(carName);
    } 

    public void avg() 
    {
        System.out.println(carName + " average is about 20 km/l.");
    }

    public void mode() 
    {
        System.out.println(carName + " mode is Sedan.\n");
    }

      
}

class Santro extends Car
{
    Santro(String carName) 
    {
        super(carName);
    }

    public void avg() 
    {
        System.out.println(carName + " average is about 18 km/l.");
    }

    public void mode() 
    {
        System.out.println(carName + " mode is Hatchback.\n");
    }
}

class CarShowroom
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the name of the car model of Maruti: ");

        String marutiCarName = scanner.nextLine();
        Car myCar1 = new Maruti(marutiCarName);
        myCar1.displayCarName();
        myCar1.avg();
        myCar1.mode();

        System.out.println("Enter the name of the car model of Hyundai: ");

        String hyundaiCarName = scanner.nextLine();

        Car myCar2 = new Santro(hyundaiCarName);
        myCar2.displayCarName();
        myCar2.avg();
        myCar2.mode();
        
    }

}