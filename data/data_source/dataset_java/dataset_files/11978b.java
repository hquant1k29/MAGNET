public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    Map<Character, Long> counts = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    StringBuilder sb = new StringBuilder();
		
    counts.forEach((k, v) -> sb.append(k).append(v));
		
    System.out.println(sb.toString());
		

	}


}