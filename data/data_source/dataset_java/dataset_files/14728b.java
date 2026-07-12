public class GPTCloneBench  {

public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    s.chars().forEach(c -> count[c - 'a']++);
		
    StringBuilder ans = new StringBuilder();
		
    IntStream.range(0, 26).forEach(i -> 
         {
		if(count[i] != 0) ans.append(count[i]).append((char)(i + 'a'));
		});
		
    return ans.toString();
		

	}


}