public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    Map<Character, Long> countMap = test.chars().mapToObj(c -> (char) c).collect(groupingBy(Function.identity(), counting()));
		
    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", countMap.get('a'), countMap.get('o'), countMap.get(' '), countMap.get('.'));
		

	}


}