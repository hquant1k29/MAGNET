public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    String binaryString = Integer.toBinaryString(N);
		
    for (int i = 0;
		 i < binaryString.length();
		 i++)  {
		
        int current = 0;
			
        while (binaryString.charAt(i) == '0' && ++i < binaryString.length()) current++;
			
        result = Math.max(result, current);
			
    
		}
    return result;
		

	}


}