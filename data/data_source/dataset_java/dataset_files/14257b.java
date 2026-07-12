public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "The quick brown fox jumped over the lazy dog.";
		
    Map<Character, Long> count = str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", count.getOrDefault('a', 0L)+count.getOrDefault('A', 0L), count.getOrDefault('o', 0L)+count.getOrDefault('O', 0L), count.getOrDefault(' ', 0L), count.getOrDefault('.', 0L));
		

	}


}