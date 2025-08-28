package Enum;

public class Switchstatemetinenum {
	  // Defining an enum for days of the week
    enum Day {
        SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
    }
    public static void main(String[] args) {
    	 Day d = Day.MONDAY;

         // Using switch to handle different enum constants
         switch (d) {
             case MONDAY:
                 System.out.println("It's Monday! Start of the work week.");
                 break;
             case FRIDAY:
                 System.out.println("It's Friday! Almost the weekend.");
                 break;
             case SUNDAY:
                 System.out.println("It's Sunday! Time to relax.");
                 break;
             default:
                 System.out.println("It's a regular day.");
                 break;
         }
	}
}


//switch: More efficient and easier to read when you need to handle multiple values from an enum.
//It allows you to check each enum constant against multiple possible values in a concise manner.