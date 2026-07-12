public class GPTCloneBench  {

private static void removeEven (int [] k, int n)  {
	
    int tail = 0;
		
    for (int i = 0;
		
    i < n;
		 i++)  {
		
    	if (k[i] % 2 == 1)  {
			
        	k[tail] = k[i];
				
            tail++;
				
        
			}
    
		}
    for (int i = tail;
		 i < n;
		 i++)
        k[i] = 0;
		

	}


}