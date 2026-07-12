public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    s.chars().distinct().mapToObj(c -> Character.toString((char) c)).forEach(c -> System.out.printf("%s%d", c, s.length() - s.replace(c, "").length()));
		

	}


}