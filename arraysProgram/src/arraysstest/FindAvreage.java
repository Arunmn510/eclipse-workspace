package arraysstest;

public class FindAvreage {
	
  public static String average(int arr[]) {
        // code here
         double price=0;
         double average=0;
       
        
        for(int i =0; i<arr.length; i++)
        {
             price = price + arr[i];
            
        }
        
        average = (price/arr.length);
        
        return   average + "";
  }
  
  public static void main(String[] args) {
		
		
		int[] arr= {1,2,3,4,5};
		
		average(arr);
		
		System.out.println(average(arr));
}
	}

