public class GPTCloneBench  {

 public static int[] front11(int[] a, int[] b)  {
	
    int alen = (a != null) ? a.length : 0;
		
    int blen = (b != null) ? b.length : 0;
		
    if (blen == 0 && alen == 0)  {
		
        return new int[0];
			
    
		}
    int[] result = new int[Math.max(alen,blen)];
		
    if (alen > 0)  {
		
        result[0] = a[0];
			
    
		}
    if (blen > 0)  {
		
        result[1] = b[0];
			
    
		}
    return result;
		

	}


}