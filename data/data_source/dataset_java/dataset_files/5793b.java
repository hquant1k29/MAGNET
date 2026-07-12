public class GPTCloneBench  {

private static int solution (int N)  {
	
    int maxGap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    System.out.println ("split using binaryString " + binaryStr);
		
    String [] zeroArrays = binaryStr.split ("1");
		    for (int i=0;
		 i<zeroArrays.length;
		 i++)  {
		
        int currentGap = zeroArrays[i].length;
			
        if (currentGap > maxGap)
            maxGap = currentGap;
			
    
		}    return maxGap;
		

	}


}