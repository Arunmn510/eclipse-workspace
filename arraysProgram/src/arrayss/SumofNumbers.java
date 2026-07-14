package arrayss;

import java.util.Arrays;

public class SumofNumbers {

	public static void main(String[] args) {
		
		int [] num= {1,2,3,4,55,55,44};
		int [] store=new int[num.length];
		int sum =0;
		int j = 0;
		
		for(int a:num) {
			sum=sum+a;
			store[j]=sum;//output stores in new array
			j++;
			System.out.println(sum);
		}
		System.out.println(Arrays.toString(store));//printing new array
	}

}
