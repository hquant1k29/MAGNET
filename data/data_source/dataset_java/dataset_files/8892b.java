public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    int n = a.length;
		
    for (int i = 0;
		 i < n;
		 i++)  {
		
        int r = (int) (Math.random() * (n - i));
			
        Object temp = a[i];
			 
        a[i] = a[r + i];
			 
        a[r + i] = temp;
			
    
		}

	}


}