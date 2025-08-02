//print Avearge of elements

import java.util.*;
class AverageOfElements {
	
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
		
		int sum = 0;
		for(int i=0; i<arr.length; i++) {
			sum = sum + arr[i];

		}
		System.out.println("Average Of Elements:" + sum/size);
	}
}
