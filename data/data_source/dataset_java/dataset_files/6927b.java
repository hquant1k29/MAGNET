public class GPTCloneBench  {

  public static int[] front11 (int[] a, int[] b)  {
	
    if (a != null && a.length > 0 && b != null && b.length > 0)  {
		
        return new int[]  {
			a[0], b[0]
			};
    
		} else if (a != null && a.length > 0)  {
		
        return new int[]  {
			a[0]
			};
    
		} else if (b != null && b.length > 0)  {
		
        return new int[]  {
			b[0]
			};
    
		} else  {
		
        return new int[0];
			
    
		}

	}


}