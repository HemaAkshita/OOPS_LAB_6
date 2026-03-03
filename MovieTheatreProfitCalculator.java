
import java.util.Scanner;

class MovieTheatreProfitCalculator
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter no of attendees : " );
        int attendees = scanner.nextInt();
        ProfitPerShow puppetShow = new ProfitPerShow(364);

        float profit = puppetShow.profit();
        System.out.println("The profit of the show is $" + profit);

    }
    
}

class ProfitPerShow
{
    int Attendees;
    float performanceCost = 20.0f;
    float perHeadExpenditure = 0.50f;
    float ticketCost = 5.00f;

    ProfitPerShow(int Attendees)
    {
        if (Attendees > 0)
        {
            this.Attendees = Attendees;
        }
        else
        {
            System.out.println("Enter valid number of attendees!");
        }
        
    }

    float profit()
    {
        float totalIncome = Attendees*ticketCost;
        float profit = totalIncome - performanceCost - (perHeadExpenditure*Attendees);

        return profit;
    }

}