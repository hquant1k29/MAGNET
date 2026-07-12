public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    final StringBuilder result = new StringBuilder();
		
    s.chars().distinct().forEach(c -> result.append((char)c).append((int)s.chars().filter(x -> x == c).count()));
		
    System.out.println(result.toString());
		

	}


}