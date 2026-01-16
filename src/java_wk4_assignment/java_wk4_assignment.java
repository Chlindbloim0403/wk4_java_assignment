package java_wk4_assignment;

public class java_wk4_assignment {

	public static void main(String[] args) {

// 1. 		
		
		int[] ages = new int[8];
		ages[0] = 3;
		ages[1] = 9;
		ages[2] = 23;
		ages[3] = 64;
		ages[4] = 2;
		ages[5] = 8;
		ages[6] = 28;
		ages[7] = 93;

		System.out.println("#1a " + ages[ages.length - 1] + " - " + ages[0] + " = " + subtractFirstFromLast(ages));	
		
		int [] ages2 = new int[9];
		ages2[0] = 3;
		ages2[1] = 9;
		ages2[2] = 23;
		ages2[3] = 64;
		ages2[4] = 2;
		ages2[5] = 8;
		ages2[6] = 28;
		ages2[7] = 93;
		ages2[8] = 63;
		System.out.println("#1b " + ages2[ages2.length - 1] + " - " + ages[0] + " = " + subtractFirstFromLast(ages2));
		
		int sum = 0;
		
		for (int age : ages) {
			sum += age;
		}
			int average = sum / ages.length;
			System.out.println("#1c Average of original array: " + average);
		
			System.out.println("#2a Average name length and #2b Concatenated names list");
			
			avgLength("Sam", "Tommy", "Tim", "Sally", "Buck", "Bob");	
		
		
	}

public static int subtractFirstFromLast(int[] ages) {
	int difference = (ages[ages.length-1] - ages [0]);
	return difference;
	
}
	
public static void avgLength(String a, String b, String c, String d, String e, String f) {
	int sum = 0;
	String[] names = {a, b, c, d, e, f};	
	
	for (String name : names) {
		sum += name.length();
	}
	
	double averageLength = sum/names.length;
	System.out.println(averageLength);
	
	String concatenatedResults = "";
	for (String name : names) {
		concatenatedResults = concatenatedResults + name + " ";
	} 
	System.out.println(concatenatedResults);
	
	// 3. // arrayName[arrayName.length - 1]
	
	// 4. // // arrayName[0]
	
	int[] nameLengths = new int[names.length];
	
	for (int i = 0; i < names.length; i++) {
		nameLengths[i] = names[i].length();
	
	}
	
	
	int sumOfLengths = 0;	
	for (int length : nameLengths) {
		sumOfLengths += length;
	}
	
		System.out.println("#6 Sum of lengths: " + sumOfLengths);
	}
	
public static String multiplyString(String word, int n)	{
	String multipliedString = "";
	for(int i = 0; i < n; i++) {
		multipliedString += word;
	
	}
		return multipliedString;
}
	
public static String createFullName(String firstName, String lastName) {
	return (firstName + " " + lastName);
}

public static boolean greaterThanOneHundred(int[] numbers) {
	int sum = 0;
	for (int num : numbers) {
		sum += num;
	}
	if (sum>100) {
		return true;
	} else {
		return false;
	}
}

// 10. 

public static double avgOfDoubles(double[] dbls) {
	double sum = 0;
	for (double d : dbls) {
		sum += d;
	}
	double avgDbl = sum / dbls.length;
	return avgDbl;
		
}

// 11. 

public static boolean firstArrayGreater(double[] array1, double[] array2) {
	if (avgOfDoubles(array1) > avgOfDoubles(array2)) {
		return true;	
	} else {
		return false;
	}
}

// 12. 

public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
	if (isHotOutside && (moneyInPocket>10.50)) {
		return true;
	} else {
		return false;
	}
}




	
}
