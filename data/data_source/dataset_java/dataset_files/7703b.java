public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    int n = a.length;
		
        for (int i = 0;
		 i < n;
		 i++)  {
		
        int min = i;
			
        int max = n-1;
			
        int r = min + (int)(Math.random()*(max - min + 1));
			
            Object temp = a[i];
			
            a[i] = a[r];
			
            a[r] = temp;
			
        
		}

	}


}