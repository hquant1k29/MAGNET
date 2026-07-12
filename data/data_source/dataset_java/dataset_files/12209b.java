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
			
    
		} else if (blen > 0)  {
		
        result[0] = b[0];
			
    
		}
    int[] finalResult = new int[result[0] != 0 ? 1 : 0];
		
    if (result[0] != 0)  {
		
        finalResult[0] = result[0];
			
    
		}
    return finalResult;
		

	}


}