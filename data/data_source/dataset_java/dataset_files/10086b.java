public class GPTCloneBench  {

public static void main(String[] args)  {
	
    final var counts = new java.util.HashMap<Character,Integer>();
		
    "aaabbbbbaccc".chars().forEach(ch -> counts.merged((char)ch, 1, Integer::sum));
		
    counts.forEach((ch, count) -> System.out.println(ch + String.valueOf(count)));
		

	}


}