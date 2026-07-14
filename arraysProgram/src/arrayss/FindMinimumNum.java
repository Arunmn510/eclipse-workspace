package arrayss;

public class FindMinimumNum {

	public static void main(String[] args) {
		int[] num= {122,23,32,433,53,61,17,8,5};
		int[] store=new int[num.length];
		int j =0;
		int min=num[0];
		
		for(int a:num) {
			if(a<min) {
				min=a;
				store[j]=min;
				j++;
//				System.out.println(min);
			}
		}
		System.out.println(min);
	}
}
