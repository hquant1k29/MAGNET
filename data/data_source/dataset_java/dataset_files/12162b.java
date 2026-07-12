public class GPTCloneBench  {

public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    s.chars().forEach(c -> count[c - 'a']++);
		
    StringBuilder ans = new StringBuilder();
		
    IntStream.rangeClosed('a', 'z').filter(i -> count[i-'a']>0)
        .forEach(i -> ans.append(count[i - 'a']).append((char)i));
		
    return ans.toString();
		

	}


}