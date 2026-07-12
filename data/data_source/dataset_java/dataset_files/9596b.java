public class GPTCloneBench  {

public static int[] front11(int[] a, int[] b)  {
	
     int alen = a != null ? a.length : 0;
		
     int blen = b != null ? b.length : 0;
		
     int[] retArr = new int[(alen > 0 && blen > 0) ? 2 : (alen > 0 || blen > 0 ? 1 : 0)];
		    if(alen > 0 && blen > 0)  {
		
        retArr[0] = a[0];
			
        retArr[1] = b[0];
			
    
		} else if(alen > 0)  {
		
        retArr[0] = a[0];
			
    
		} else if(blen > 0)  {
		
        retArr[0] = b[0];
			
    
		}
    return retArr;
		

	}


}