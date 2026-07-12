public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    int n = a.length;
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        int r = (int) (Math.random() * (n - i)) + i;
			
        Object swap = a[r];
			
        a[r] = a[i];
			
        a[i] = swap;
			
    
		}

	}


}