public class GPTCloneBench  {

private static void removeEven (int [] k, int n)  {
	
    int counter = 0;
		
    for (int i = 0;
		
    i < n;
		 i ++)  {
		
        if (k [i] % 2 != 0)  {
			
            k [counter] = k [i];
				
            counter ++;
				
        
			}   
    
		}
    for (int i = counter;
		
    i < n;
		 i ++) k [i] = 0;
		

	}


}