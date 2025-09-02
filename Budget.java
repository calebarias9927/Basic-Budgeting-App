public class Budget {

    
    public static void main(String[] args) {
        //**************
        // Project 1
        //**************
        System.out.println("\n*********** Budget Calculator ***********n");
        
        // Add your code here 
        int monthlyRent = 625;
        int internetBill = 27;
        int groceryBill = 250;
        int monthlyFun = 150;
        int hourWage = 10;

        int moneyPerMonth = (monthlyRent + internetBill + groceryBill + monthlyFun);
        int hoursPerMonth = (moneyPerMonth / hourWage);
        int hoursPerWeek = (hoursPerMonth / 4);
        int additionalSavings = (hoursPerWeek + 10);

        System.out.println("Your hourly wage is " + hourWage);
        System.out.println("You owe $ " + monthlyRent + " for rent.");
        System.out.println("You owe $ " + internetBill + " for internet.");
        System.out.println("You owe $ " + groceryBill + " for groceries.");
        System.out.println("You owe $ " + monthlyFun + " for fun.");

        System.out.println("The amount of money you need to make this month is $ " + moneyPerMonth + ".");
        System.out.println("The amount of hours you need to work per week is " + hoursPerWeek + " hours");
        System.out.println("For an additional $100 in savings this month, you need to work " + additionalSavings + " hours.");

    }

    



    

}
