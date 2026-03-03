
import java.util.Scanner;

class Space3D
{
    int x, y, z;

    Space3D(int x, int y, int z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    void viewPoint()
    {
        System.out.println(x + "," + y + "," + z);
    }

    double calculateMagnitude()
    {
        double distance = Math.pow(Math.pow(x,2) +  Math.pow(y,2) +  Math.pow(z,2), 0.5);

        return distance;
    }

}

class Space3DRepresentation
{
    public static void main(String [] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the coordinates of the plane");

        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int z = scanner.nextInt();

        Space3D home = new Space3D(x,y,z);
        home.viewPoint();
        double magnitude = home.calculateMagnitude();
        System.out.println("Magnitude: " + magnitude);

    }
}