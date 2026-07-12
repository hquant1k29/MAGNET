public class GPTCloneBench  {

public static String numLetters(String s)  {
	
    StringBuilder ans = new StringBuilder();
		
    s.chars().distinct().sorted()
        .forEach(c -> ans.append((int)s.chars().filter(ch -> ch == c).count()).append((char)c));
		
    return ans.toString();
		

	}


}