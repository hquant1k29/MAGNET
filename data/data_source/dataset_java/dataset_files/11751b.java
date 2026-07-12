public class GPTCloneBench  {

  public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String [] gaps = binary.split ("1");
		
    int maxGap = gaps[0].length();
		  
    for (int i = 0;
		 i < gaps.length-1;
		 i++)  {
		  
        if(gaps[i].length() > maxGap)  {
			 
            maxGap = gaps[i].length();
				 
        
			}  
    
		}
    return maxGap;
		
    

	}


}