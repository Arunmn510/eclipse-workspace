package arrayss;

public class Search {

	public static void main(String[] args) {
		int[] a= {1,2,0,4,0,5,9,0,};
		
		int count=0;
		
		for(int i =0;i<a.length;i++) {
			
			if(a[i]==0) {
				
			count++;
			}
		}
		System.out.println(count);
	}
}