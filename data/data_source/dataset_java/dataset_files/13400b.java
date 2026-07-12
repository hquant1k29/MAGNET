public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0;
		
    int count = 0;
		
    char[] binary = Integer.toBinaryString(N).toCharArray();
		
    for (char b : binary)  {
		
        if (b =='0')  {
			
            count++;
				
        
			} else  {
			
            gap = count > gap ? count : gap;
				
            count = 0;
				
        
			}
    
		}
    return gap;
		

	}


}