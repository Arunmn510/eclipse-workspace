package arraysstest;
import java.util.Arrays;

public class Find2largest {

		public static void main(String[] args) {
			
			int [] num= {1,22,33,44,5,99,877};
			int max= num[0];
			int min=num[0];
			
				Arrays.sort(num);
				
				System.out.println(num.length-2);
				System.out.println(num[num.length-2]);
				
			
				for(int a : num) {		
				if(a>max && a<min){
					max=a;
					min=a;
				}
			}
				System.out.println(max);
				System.out.println(min);
				
				for(int b : num) {
					if(b<min) {
						min=b;
					}
				}
		System.out.println(min);
		}
	}

//LargestNumber = 0;
//SecondLargestNumber = 0;
//
//
//for(int i = 0; i > arry.lenght; i++) {
//	
//	if(arry[i] > LargestNumber) {
//		
//		SecondLargestNumber = LargestNumber;
//		LargestNumber = arry[i];
//	}else if(arry[i] > SecondLargestNumber) {
//		SecondLargestNumber = arry[i];
//	}
//	System.out.println(SecondLargestNumber);
//	System.out.println(LargestNumber);
//}