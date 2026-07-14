package arrayss;

public class Sumofnum {

	public static void main(String[] args) {
		int [] a= {1,2,3,4,5,6};
		int total=0;
		for(int a1:a) {
		total =total+a1;
		System.out.println(total);
		}

		
		for(int i =0;i<a.length;i++) {
			int b= a[i];
			total =total+b;
			System.out.println(total);
			}

		int[] a1= {2,3,5,6,7,87};
		int totall=0;
		for(int x1:a1) {
			totall+=x1;
			totall=totall+x1;
			System.out.println(totall);
		}
	}
}
