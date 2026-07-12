public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    StringTokenizer st = new StringTokenizer(Integer.toBinaryString(N), "1");
		
    while (st.hasMoreTokens())  {
		
        result = Math.max(result, st.nextToken().length());
			
    
		}
    return result;
		

	}


}