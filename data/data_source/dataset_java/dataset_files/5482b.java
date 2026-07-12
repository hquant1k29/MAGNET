public class GPTCloneBench  {

public int solution (int N)  {
	
    String binary = Integer.toString (N, 2);
		
    int largestGap = 0;
		
    int gap = 0;
		
    for (int i = 1;
		 i < binary.length ();
		 i ++)  {
		
        if (binary.charAt (i) == '0')  {
			
            gap ++;
				
        
			}
        if (gap > largestGap && i < binary.length ())  {
			
            largestGap = gap;
				
        
			}
        gap = 0;
			
    
		}
    return largestGap;
		

	}


}