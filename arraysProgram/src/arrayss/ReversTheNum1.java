package arrayss;

public class ReversTheNum1 {

	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6,7,8};
		int[] store =new int[a.length];
		int j=0;
		
		for(int i =a.length-1;i>=0;i--) {

			int temp =a[i];
			 store[j]=temp;
			
			System.out.println(temp);  //array store in temprory variable
			System.out.println(store[j]);//array store in new array with j variable
		}
	}
}



//public static void main(String[] arg)
//{
//	int[] array = {7,6,5,4,3,2,1};
//	int length = array.length;
//
//	int[] reverse = new int[length];   
//
//	int j = 0;
//
//	for(int i = length - 1; i >= 0; i--)
//	{
//	    reverse[j] = array[i];
//	    j++;
//	}
//
//	for(int i = 0; i < length; i++)
//	{
//	    System.out.print(reverse[i]);
//	}
