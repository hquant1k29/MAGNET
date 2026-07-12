public class GPTCloneBench  {

private static int countZeros (int [] f)  {
	
    int zeros = 0;
		
    for (int i: f)  {
		
        zeros += (i==0) ? 1 : 0;
			
    
		}
    return zeros;
		

	}


}