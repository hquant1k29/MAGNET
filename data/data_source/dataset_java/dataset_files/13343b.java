public class GPTCloneBench  {

 public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    List<Integer> binaryList = new ArrayList<>();
		
    for (int i = 0;
		 i < binary.length();
		 i ++)  {
		
        if (binary.charAt(i) == '1')  {
			
            binaryList.add(1);
				
        
			} else  {
			
            binaryList.add(0);
				
        
			}
    
		}
    int biggestGap = 0;
		
    int gapLength = 0;
		
    for (int i = 0;
		 i < binaryList.size();
		 i++)  {
		
        if (binaryList.get(i) == 0)  {
			
            gapLength++;
				
        
			} else  {
			
            if (gapLength > biggestGap)  {
				
                biggestGap = gapLength;
					
            
				}
            gapLength = 0;
				
        
			}
    
		}
    return biggestGap;
		

	}


}