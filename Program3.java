//find second largest element in an array

import java.util.*;
class SecondLargestElement {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		int arr[] = new int[size];
		
		int maxele = Integer.MIN_VALUE;
		int second = 0;

		for(int i=0; i<arr.length; i++) {

			System.out.println("Enter Array Elements");
			int ele = sc.nextInt();
			arr[i] = ele;
		}

		for(int i=0; i<arr.length; i++) {

			if(arr[i] > maxele) {
				maxele = arr[i];
			}
		}
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i]>second && arr[i]<maxele) {
				second = arr[i];
			}
		}
		System.out.println("Second Largest Element: " + second);
	}
}
