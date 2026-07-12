public class GPTCloneBench  {

  public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    int maxGap = 0;
		
    int currentGap = 0;
		
    for (int i=0;
		 i<binary.length();
		 i++)  {
		
        if (binary.charAt(i) == '1')  {
			
            if (currentGap > maxGap)  {
				
                maxGap = currentGap;
					
            
				}
            currentGap = 0;
				
        
			}
        else  {
			
            currentGap++;
				
        
			}
    
		}
    return maxGap;
		

	}


}