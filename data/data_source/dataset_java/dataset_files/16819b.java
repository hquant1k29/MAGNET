public class GPTCloneBench  {

 public static int solution(Integer number)  {
	
    String binary = Integer.toBinaryString(number);
		
    String[] gapsString = binary.split("1");
		
    int maxGap = 0;
		
    for (int i = 0;
		 i < gapsString.length;
		 i++)  {
		
        if (binary.endsWith("1") == true && i == gapsString.length-1) break;
			 
        int gapLength = gapsString[i].length();
			
        if (gapLength > maxGap) maxGap = gapLength;
			
    
		}    return maxGap;
		

	}


}