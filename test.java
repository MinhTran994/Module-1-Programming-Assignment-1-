//MINH TRAN
//Module 1 Programming Assignment (1)
public class test 
{
    public static double footToMeter(double foot)
    {
        return 0.305*foot;
    }

    public static double meterToFoot(double meter)
    {
        return 3.279*meter;
    }
    public static void main(String[] args)
    { 
       // i google how to display the table and decimal
        System.out.printf("%-10s %-10s%n", "Feet", "Meters");
        for (double foot = 1; foot <= 10; foot++) //+1
        {
            double meter = footToMeter(foot);
            System.out.printf("%-10.1f %-10.3f%n", foot, meter);
        }
    

       
        System.out.printf("%-10s %-10s%n", "Meters", "Feet"); 
        for(double meter = 20; meter<=65;meter+=5)//+5
        {
            double foot= meterToFoot(meter);
            System.out.printf("%-10.1f %-10.3f%n", meter, foot);
        }
    }


}