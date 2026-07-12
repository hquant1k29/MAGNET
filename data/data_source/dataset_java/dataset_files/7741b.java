public class GPTCloneBench  {

 static void shuffleArray (int [] ar)   {
	
    int n = ar.length;
		
    for (int i = 0;
		 i < n;
		 i++)   {
		
        int r = i + (int)(Math.random() * (n-i));
			  
        int temp = ar[r];
			
        ar[r] = ar[i];
			
        ar[i] = temp;
			
    
		}

	}


}