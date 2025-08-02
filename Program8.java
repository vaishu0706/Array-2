//Occurence of elements

import java.util.*;
class CountOfOccurence {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size Of An Array: ");
		int size = sc.nextInt();

		char arr[] = new char[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Elements: ");
			char cha = sc.next().charAt(0);
			arr[i] = cha;
		}

		System.out.println("Enter Element To Search:");
		char search = sc.next().charAt(0);

		int count = 0;
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] == search) {
				count++;
			}
		}
		System.out.println(count);
	}
}
