public class GPTCloneBench  {

public static String numLetters(String s) {
	
    StringBuilder ans = new StringBuilder();
		
    long freq;
		
    for(char c='a';
		 c<='z';
		 c++) {
		
        freq = s.chars().filter(ch -> ch == c).count();
			
        if(freq > 0 ) ans.append(freq).append(c);
			
    
		}
    return ans.toString();
		

	}


}