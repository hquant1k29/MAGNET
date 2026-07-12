public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    int n = a.length;
		
    
    for (int i = 0;
		 i < n;
		 i++)  {
		 
        int r = (i + (int) Math.ceil(Math.random() * (n - i - 1)));
			 
        Object temp = a[i];
			
        a[i] = a[r];
			
        a[r] = temp;
			
    
		}

	}


}