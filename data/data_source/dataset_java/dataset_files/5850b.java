public class GPTCloneBench  {

public int solution (int N)  {
	
    String binary = Integer.toString (N, 2);
		
    int largestGap = 0;
		
    int gap = 0;
		
    int i = 1;
		
    while (i < binary.length ())  {
		
        if (binary.charAt (i) == '0')  {
			
            gap ++;
				 
            i ++;
				                     
        
			}
        if (gap > largestGap && i < binary.length ())  {
			
            largestGap = gap;
				
        
			}                                                   
        gap = 0;
			
    
		}
    return largestGap;
		

	}


}