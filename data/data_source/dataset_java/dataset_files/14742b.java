public class GPTCloneBench  {

  public static int[] front11(int[] a, int[] b)  {
	
    int alen = a != null ? a.length : 0;
		
    int blen = b != null ? b.length : 0;
		
    int[] result = new int[2];
		
    if (alen > 0 && blen > 0)  {
		
        result[0] = a[0];
			
        result[1] = b[0];
			
        return result;
			
    
		} else if (alen > 0)  {
		
        result[0] = a[0];
			
        return result;
			
    
		} else if (blen > 0)  {
		
        result[0] = b[0];
			
        return result;
			
    
		} else  {
		
        return result;
			
    
		}

	}


}