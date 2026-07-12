public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString(N).replaceAll("0+$", "");
		
    for (String zeroChunk : binaryStr.split("1"))  {
		
        gap = Math.max(gap, zeroChunk.length());
			
    
		}
    return gap;
		

	}


}