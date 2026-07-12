public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    java.util.Map<Character, Long> counts = s.chars().mapToObj(c -> (char) c).collect(java.util.stream.Collectors.groupingBy(java.util.function.Function.identity(), java.util.stream.Collectors.counting()));
		
    System.out.println(counts.entrySet().stream().map(e -> "" + e.getKey() + e.getValue()).collect(java.util.stream.Collectors.joining()));
		

	}


}