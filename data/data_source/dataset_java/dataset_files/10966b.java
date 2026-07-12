public class GPTCloneBench  {

private static int solution(int N)  {
	
    String[] zeros = Integer.toBinaryString(N).split("1");
		
    int gap = 0;
		
    for (String zero : zeros)  {
		
        gap = Math.max(gap, zero.length());
			
    
		}
    return gap;
		

	}


}