public class GPTCloneBench  {

 
public int solution (int N)  {
	
    String binNumber = Integer.toString (N, 2);
		
    int largestGap = 0;
		
 
    for (int i = 0;
		 i < binNumber.length ()-1;
		 i++)  {
		
        int gap =0;
			
        if (binNumber.charAt(i) == '0' && binNumber.charAt(i+1) == '0')  {
			
            gap ++;
				
            while (i < binNumber.length ()-1 && binNumber.charAt (i+1) == '0')  {
				
                gap ++;
					
                i ++;
					
            
				}
            if (gap > largestGap)  {
				
                largestGap = gap;
					
            
				}
        
			}
    
		}
    return largestGap;
		

	}


}