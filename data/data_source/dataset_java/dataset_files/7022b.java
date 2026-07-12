public class GPTCloneBench  {

 private static int solution(int N)  {
	
    int gap = 0;
		
    String str = Integer.toBinaryString(N).replaceAll("0+$", "");
		
    String[] parts = str.split("1+");
		
    for(String part : parts)  {
		
        gap = Math.max(gap, part.length());
			
    
		}
    return gap;
		

	}


}