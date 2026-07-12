public class GPTCloneBench  {

public static int solution(Integer number)  {
	
    String binary = Integer.toBinaryString(number);
		
    List<Integer> gapLengths = new ArrayList<>();
		
    
    for (String gap : binary.split("1"))  {
		
        if (gap.contains("0"))  {
			
            gapLengths.add(gap.length());
				
        
			}
    
		}
    
    return Collections.max(gapLengths);
		

	}


}