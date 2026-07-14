package arraysstest;
import java.util.*;

public class RemoveDuplicates {

	public static void main(String[] args) {
	
		List<Integer> arun=new ArrayList<>();
		
		arun.add(1);
		arun.add(1);
		arun.add(1);
		arun.add(2);
		arun.add(2);
		arun.add(3);
		arun.add(3);
		arun.add(4);
		arun.add(4);
		arun.add(4);
		arun.add(5);
		arun.add(5);
		
		 for(int i = 1; i < arun.size(); i++) {

	            if(arun.get(i).equals(arun.get(i-1)) && arun.get(i) != 9) {
	                arun.remove(i);
	                i--;   
	            }
	        }

	        System.out.println(arun);
		
	        
	        for(int i = 0; i < arun.size(); i++) {

	            for(int j = i + 1; j < arun.size(); j++) {

	                if(arun.get(i).equals(arun.get(j))) {
	                    arun.remove(j);
	                    j--; 
	                }
	            }
	        System.out.println(arun);
	        
//	        
//	        for(int a:arun) {
//	        	if(!arun.contains(a)) {
//	        		arun.add(a);
//	        	}	
//	        }
	       // System.out.print(arun);
	        
//for(int a=0;a<=arun.size();a++) {
//	//if(a==a && a != a) {
//		if(arun.get(a)==arun.get(a) && arun.get(a) != arun.get(a)) {
//	}
//	System.out.println(a);
//}
//	      
//	              }
//	        }
//
//	
//
//	   
//
//	        List<Integer> arun = new ArrayList<>();
//
//	        arun.add(1);
//	        arun.add(1);
//	        arun.add(1);
//	        arun.add(2);
//	        arun.add(2);
//	        arun.add(3);
//	        arun.add(3);
//	        arun.add(4);
//	        arun.add(2);
//	        arun.add(4);
//	        arun.add(3);
//	        arun.add(8);
//	        arun.add(1);

//	        for(int i = 0; i < arun.size(); i++) {
//
//	            for(int j = i + 1; j < arun.size(); j++) {
//
//	                if(arun.get(i).equals(arun.get(j))) {
//	                    arun.remove(j);
//	                    j--; 
//	                }
//	            }
//	        }
//
//	        System.out.println(arun);
//	  
//	        int[] arun= {1,1,1,2,2,2,3,3,3,4,4,4,5,5,5};
//	        
//	        int i=0;
//	        for (int j = 1; j < arun.length; j++) {
//	            if (arun[i]!=arun[j]) {
//	                i++;
//	                arun[i]=arun[j];
//	            }
//	        }
//	      //  return i;
//	        System.out.println(i);
	    }
	
	}}


