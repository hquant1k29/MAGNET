public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString(number);
		
    int [] gaps= new int [binary.length ()];
		
    int maxGap= 0;
		
    int count = 0;
		
    for (char digit : binary.toCharArray ()) {
		
        if (digit == '0')  {
			
            count++;
				
            if (count > maxGap)  {
				
                maxGap= count;
					
            
				}
        
			} else  {
			
            count= 0;
				
        
			}
    
		}
    return maxGap;
		

	}


}