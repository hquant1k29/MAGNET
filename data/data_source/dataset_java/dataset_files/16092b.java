public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
    int counter = 0;
		
    for(int i : k)  {
		
        if(i % 2 == 1) 
            k[counter++] = i;
			
    
		}
    for(;
		 counter < n;
		 counter++)  {
		
        k[counter] = 0;
			
    
		}

	}


}