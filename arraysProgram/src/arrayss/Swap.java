package arrayss;

import java.util.Arrays;

public class Swap {

	public static void main(String[] args) {
		int[] arun= {1,2,3,4,5,6,7};
		
		 //arun [1] = 55;
		//int b = arun[arun.length-1];
		
		//int bb=arun[arun.length-1];
	
		for(int i=0;i<=arun.length-1;i++) {
			System.out.println(arun[i]);	
		
			for(int j =arun.length-1;j>=i;j--) {
				System.out.print(arun[j]);
			}
			//System.out.println(arun[i]);
			
			
//				System.out.println(Arrays.toString(arun));
//				System.out.println(bb);
//				System.out.println(a);
	//			System.out.println(b);
//				System.out.println(Arrays.toString(a));
			}
	}
}
