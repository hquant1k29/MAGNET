public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0;
		
    int length;
		
    String[] zeroArray = Integer.toBinaryString(N).split("1");
		
    for (String s : zeroArray)  {
		
        length = s.length();
			
        if (length > gap)  {
			
            gap = length;
				
        
			}
    
		}
    return gap;
		

	}


}