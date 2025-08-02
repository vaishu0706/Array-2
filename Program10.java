//print the char in an array which comes before user character

import java.util.*;
class CharPrint {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		char arr[] = new char[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Array Elements: ");
			arr[i] = sc.next().charAt(0);

		}

		System.out.println("Enter Array Element: ");
		char key = sc.next().charAt(0);

		for(int i=0; i<arr.length; i++) {

			if(arr[i] != key) {
				System.out.print(arr[i] + "	" );

			} else {
				break;
		
			}
			
		}
	}
}
