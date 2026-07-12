public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    int [] gaps = new int[binary.length()];
		
    
    // Store the gaps in array 
    int j = 0;
		 
    for (int i = 0;
		 i < binary.length();
		 i++)  {
		
        if (binary.charAt(i) == '1') 
            j++;
			 
        else
            gaps[j]++;
			 
    
		}
  
    // Find the biggest gap
    int maxGap = 0;
		
    for (int i = 0;
		 i < gaps.length;
		 i++)  {
		
        if (gaps[i] > maxGap) 
            maxGap = gaps[i];
			 
    
		}
    return maxGap;
		 

	}


}