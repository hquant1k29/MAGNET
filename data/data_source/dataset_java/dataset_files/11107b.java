public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    int zeroCount = 0;
		
    int i = 0;
		    while(i < f.length)  {
		
        if (f [i] == 0)  {
			
            zeroCount++;
				
        
			}
        i++;
			
    
		}    return zeroCount;
		

	}


}