public class GPTCloneBench  {

 private static int solution (int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString(N);
		
    char[] charArray = binaryStr.toCharArray();
		
    int currentCount = 0;
		
    for(int i = 0;
		 i < charArray.length;
		 i++) {
		
        if(charArray[i] == '0') {
			
            currentCount+= 1;
				
            gap = Math.max(gap, currentCount);
				
        
			}
        else {
			
            currentCount = 0;
				
        
			}
    
		}
    return gap;
		

	}


}