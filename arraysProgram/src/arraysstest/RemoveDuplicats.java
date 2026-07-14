package arraysstest;

public class RemoveDuplicats {

	public static void main(String[] args) {
		
		int[] arr= {1,1,1,2,2,3,3,3,4,4,4,4};
		
		int lastIndexOfAnArray=removeDuplicateInArray(arr);
		
		for (int j = 0; j < lastIndexOfAnArray; j++) {
			System.out.print(arr[j]+" ");
		}
	}
	
	public static int removeDuplicateInArray(int[] arr) {
	
		int i=0;
		for (int j = 1; j < arr.length; j++) {
		    if (arr[i]!=arr[j]) {
		        i++;
		        arr[i]=arr[j];      
		    }
		}
		return i;
	}
	


}
