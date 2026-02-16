import java.util.Scanner;

public class Costomer {

    public static void main(String[] args) {
        Scanner inputBuff0bj = new Scanner(System.in);


        //login
        System.out.println("for Customer enter 1 for Admin enter 2");
        String mainChoice = inputBuff0bj.nextLine();
        boolen exit = true ;

        while (exit);{

            if (mainChoice.equals("1")) ;
            {

                //for customer
                System.out.println("choose (1 or 2 or 3)");
                System.out.println(" 1- create a ticket");
                System.out.println(" 2- select a priority");
                System.out.println(" 3- exit");
                inputBuff0bj.nextLine();


                //create
                System.out.println("enter ticket number:");
                inputBuff0bj.nextLine();
                System.out.println("add description:");
                inputBuff0bj.nextLine();

                //select
                System.out.println("select a priority by typing the number 1-LOW 2-MEDIUM 3-HIGH");
                inputBuff0bj.nextLine();
            }
        }



        if (mainChoice.equals("2")); {

            //for admin
            System.out.println("welcome to admin submenu");
            System.out.println("enter the password:");
            inputBuff0bj.nextLine();


            System.out.println("choose (1 or 2 or 3)");
            System.out.println("1- viewing a ticket's in array list");
            System.out.println("2- update the ticket modify");
            System.out.println("3- exit the submenu.");
            inputBuff0bj.nextLine();
        }

    }
}
