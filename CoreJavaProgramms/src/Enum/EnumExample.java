package Enum;

public class EnumExample {
	 enum Day {
	        SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
	    }
	 public static void main(String[] args) {
		 // Using the enum constants
	        Day d = Day.FRIDAY;

	        // Using a switch-case with enums
	        switch (d) {
	            case MONDAY:
	                System.out.println("Start of the week!");
	                break;
	            case FRIDAY:
	                System.out.println("End of the week!");
	                break;
	            default:
	                System.out.println("Midweek!");
	        }

	        // Accessing enum constant methods
	        System.out.println("Today is " + d);
	        System.out.println("Ordinal of today: " + d.ordinal()); // Ordinal value of FRIDAY
	    }
	}

// In Java, an enum (short for "enumeration") is a special data type that represents a collection of constants (unchangeable variables, like final variables).
//Enums are typically used to define a set of named constants that can represent a range of values in a type-safe manner

//Built-In Methods: Enums come with some built-in methods such as values(), valueOf(), and ordinal().
             //ordinal(): Returns the position of the constant in the enum (0-based index).
             //valueOf(): Converts a string to the corresponding enum constant.
             //values(): Returns an array of all enum constants.