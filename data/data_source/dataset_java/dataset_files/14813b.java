public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0;
		
    String[] frags = Integer.toBinaryString(N).split("1+");
		    for (int i = 0;
		 i < frags.length() - 1;
		 i++)  {
		
        gap = Math.max(gap, frags[i].length());
			
    
		}
    return gap;
		

	}


}