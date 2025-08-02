//print the count of elements

import java.util.*;
class RepetitionCount {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		System.out.println("Enter Element to search:");
		int search = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		boolean value = false;
		int count = 0;
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] == search) {
				count++;
				value = true;
				
			}

		}
		if(value == true) {
			System.out.println(count);

		} else {
			System.out.println("Element Not Found);
		}
	}
}
