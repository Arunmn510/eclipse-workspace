package arrayss;

public class EvenOdd {

	public static void main(String[] args) {
		int[] num= {1,2,3,4,5,6,7,44,55};
		
		for(int i=0; i<=num.length;i++) {
			if(i%2==0) {
				System.out.println("even"+i);
			}
			else {
		System.out.println("odd"+ i);
		}
		}

		for(int a:num) {
			if(a%2==0) {
			
				System.out.println("even"+a);
			}
			else {
				System.out.println("odd"+a);
			}
		}
	
	}

}
