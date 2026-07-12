public class GPTCloneBench  {

 
public int solution (int N)  {
	
    String binaryRepresentation = Integer.toString (N, 2);
		
    int largestGap = 0;
		
    
    for (int i = 1;
		 i < binaryRepresentation.length ();
		 i ++)  {
		
        int gap = 0;
			
        while (i < binaryRepresentation.length () && binaryRepresentation.charAt (i) == '0')  {
			
            gap ++;
				
            i ++;
				
        
			}
        if (gap > largestGap && i < binaryRepresentation.length ())  {
			
            largestGap = gap;
				
        
			}
    
		}
    return largestGap;
		

	}


}