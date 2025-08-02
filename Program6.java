//Count of vowels and consonants

import java.util.*;
class CountOfVowelsAndConsonts {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		char arr[] = new char[size];
		for(int i=0; i<arr.length; i++) {
			System.out.println("Enter Array Elements: ");
			char ch = sc.next().charAt(0);
			arr[i] = ch;
		}

		int vowelsCount = 0;
		int ConsonantsCount = 0;

		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u' || arr[i] == 'A' || arr[i] == 'E' || arr[i] == 'I' || arr[i] == 'O' || arr[i] == 'U') { 

				vowelsCount++;

		} else {
			ConsonantsCount++;
			
		}
		} 
		System.out.println("Count Of Vowels " + vowelsCount);
		System.out.println("Count of Consonats " + ConsonantsCount);

	}
}
