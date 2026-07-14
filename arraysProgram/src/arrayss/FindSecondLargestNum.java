package arrayss;

public class FindSecondLargestNum {

	public static void main (String[] args) {
		
		int largest=0;
		int secondlargest = 0;
		
		int[] number = {1,2,3,1,77,61,111,99,110};
		
		for(int a:number) {
			if(a>largest) {
				secondlargest=largest ;
				largest =a;
				
	       }
			else if(a>secondlargest && largest!=a) {
				secondlargest = a;
				
			}
		}
		System.out.println(secondlargest);
		System.out.println(largest);
	}
	}
