public class GPTCloneBench  {

private static int solution(int N)  {
	
    int gap = 0;
		
    Matcher matcher = Pattern.compile("0+").matcher(Integer.toBinaryString(N));
		    while (matcher.find())  {
		
        gap = Math.max(gap, matcher.group().length());
			
    
		}
    return gap;
		

	}


}