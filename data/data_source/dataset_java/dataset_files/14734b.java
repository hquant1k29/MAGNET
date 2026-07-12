public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    int total = 0;
		    for (int i : f)  {
		
        total += (i != 0) ? 0 : 1;
			
    
		}    return total;
		

	}


}