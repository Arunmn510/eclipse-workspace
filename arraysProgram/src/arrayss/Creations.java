package arrayss;

import java.util.Arrays;

public class Creations {

	public static void main(String[] args) {
		
		int[] arun= {222222333,444444};
		
		 arun [1] = 55;
		int b = arun[0];
		
		int [] a = new int[5];
		a[0]=11;
		a[1]=22;
		a[2]=33;
		a[3]=44;
		a[4]=55;
		//a[5]=66;
		
		int bb=a[a.length-1];
		
		for(int i=0;i<=a.length;i++) {
			//System.out.println(a[i]);	
		}
		
		System.out.println(Arrays.toString(arun));
		System.out.println(b);
		System.out.println(bb);
		System.out.println(a);
		System.out.println(Arrays.toString(a));
	}
}
