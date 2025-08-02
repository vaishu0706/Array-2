//print the difference between minimum and maximum of array

import java.util.*;

class Difference {
	public static void main(String[]args) {

	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Size:");
	int size = sc.nextInt();

		int arr[] = new int[size];	

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Elements:");
			int ele = sc.nextInt();

			arr[i] = ele;
		}
		
		int minvalue = Integer.MAX_VALUE;
		int maxvalue = Integer.MIN_VALUE;
		for(int i=0; i<arr.length; i++) {

			if(arr[i] > maxvalue) {
				maxvalue = arr[i];

			} 

			if(arr[i]<minvalue) {
				minvalue = arr[i];
			}
			
		}
		System.out.println(maxvalue-minvalue);
	}
}
