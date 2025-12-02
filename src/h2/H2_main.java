package h2;
import java.util.Arrays;
public class H2_main {
	
	
	
	public static int[] change(int[] a, int[] b, int start, int end) {	
			if(Arrays.compare(a,b)!=0 & end>start) {
				int[] c=Arrays.copyOfRange(a, 0, a.length-1);
				
				return c;
			
			}	
		    if(end>start & Arrays.compare(a, b)==0) {
		    	Arrays.sort(a);
		    	int [] c = Arrays.copyOfRange(a, start, end);
		    	
		    	return c;
		    }
		    if(end<=start) {
		    	int [] c= {};
		    	
		    	return c;
		    	
		    }
		
		return a;
			
			
	  }
	  
	  
		

	
	
	
	
	
	public static void main(String[] args) {
		

	}

}
