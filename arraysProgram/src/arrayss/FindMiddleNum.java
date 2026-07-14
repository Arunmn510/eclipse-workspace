package arrayss;

public class FindMiddleNum {

	public static void main(String[] args) {
		int[] num= {1,2,3,4,5,6,7,8};
		
		int half=num.length/2;
		
		if(num.length%2!=0) {
			System.out.println("and"+num[half-1]+num[half]);
		}
		else {
		System.out.println(num[half]);
		}
	
		int[] a = {10, 20, 30, 40, 50, 60};//this is another method
		int mid = a.length / 2;
		System.out.println("Middle elements: " + a[mid - 1] + " and " + a[mid]);
	
	}
}
