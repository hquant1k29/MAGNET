public class GPTCloneBench  {

 
public int solution (int N)  {
	
    String binaryStr = Integer.toString (N, 2);
		
    int maxGap = 0;
		
    for (int i = 0;
		 i < binaryStr.length ();
		 i ++)  {
		
        int currGap = 0;
			
        while (i < binaryStr.length () && binaryStr.charAt (i) == '0')  {
			
            i ++;
				
            currGap ++;
				
        
			}
        if (currGap > maxGap && i < binaryStr.length ())  {
			
            maxGap = currGap;
				
        
			}
        currGap = 0;
			
    
		}
    return maxGap;
		

	}


}