//replace char

import java.util.*;
class ReplaceStar {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		char arr[] = new char[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Array elements:");
			arr[i] = sc.next().charAt(0);
		}


		for(int i=0; i<arr.length; i++) {

			if(arr[i] < 'a')  {
				System.out.print(" * " + "	");

			} else {
				System.out.print(arr[i] + "	");
			}
	

			

		}
	}	


}
