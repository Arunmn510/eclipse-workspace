package arrayss;

import java.util.Scanner;

public class Sortarrayno {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a no =");
		int aa=sc.nextInt();
		
		
	int [] num = {1,2,3,4,5,6,7,8,9,0,3,3,4,4,5,4,5,6,7,8,2,2,33,44,55,66,666,77,99,};
    //int [] numm=new int[100];
	boolean found =false;
	
    for(int i =0;i<num.length;i++) {
    
	if( num[i] == aa) {
	
     	System.out.println("TRUE=" + aa);
     	found=true;
        break;
		}
    }
   
	if(!found) {
		System.out.println("false");
		sc.close();
	}
	}
	}
