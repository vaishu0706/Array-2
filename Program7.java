//Convert Lowercase to uppercase

import java.util.*;
class ConvertToUppercase {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		char arr [] = new char[size];

		for(int i=0; i<arr.length; i++) {
			System.out.println("Enter Array Elements:");

			char ch = sc.next().charAt(0);
			arr[i] = ch;

		}

		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] >= 'a' && arr[i] <= 'z') {
				System.out.print((char)(arr[i]-32) + "	");

			} else {
				System.out.print(arr[i] + "	");
			}
		}
	}
}
