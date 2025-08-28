package Enum;

public class Ifstatementinenum {
	 // Defining an enum for days of the week
    enum Day {
        SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
    }
    public static void main(String[] args) {
    	Day today = Day.SUNDAY;

        // Using if-else to check the value of the enum
        if (today == Day.MONDAY) {
            System.out.println("It's Monday! Start of the work week.");
        } else if (today == Day.FRIDAY) {
            System.out.println("It's Friday! Almost the weekend.");
        } else if (today == Day.SUNDAY) {
            System.out.println("It's Sunday! Time to relax.");
        } else {
            System.out.println("It's a regular day.");
        }
    }
	}

//if-else: Good for checking a few conditions, especially when they aren't just based on the value of the enum.