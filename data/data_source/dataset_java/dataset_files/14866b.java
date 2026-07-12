public class GPTCloneBench  {

private static void removeEven(int[] k, int n)  {
	
    int counter = 0;
		
    for(int val : k)  {
		
        if(val % 2 != 0) 
            k[counter++] = val;
			
    
		}
    while(counter < n) 
        k[counter++] = 0;
		

	}


}