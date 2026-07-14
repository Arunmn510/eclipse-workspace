package arrayss;

public class PrintHalfArray {

	public static void main(String[] args) {
		
		int[] num= {11,22,33,44,55,66,77,88,99,102};
		
		int half=num.length/2;
		System.out.println(half);//print 5 means half length of array
		
		for(int i=0;i<half;i++) {
			System.out.println(num[i]);//print 1st half num
		}
		for(int i=half; i<num.length;i++) {
			System.out.println(num[i]);//print 2nd half num
		}

	}

}
