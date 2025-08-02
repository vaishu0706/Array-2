//Reverse Array

import java.util.*;
class ReverseArray {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter  size of Array Elements: ");
	       	int size = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
			System.out.println("Enter Array Elements:");
			arr[i] = sc.nextInt();
		}

		for(int i=arr.length-1; i>=0; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
