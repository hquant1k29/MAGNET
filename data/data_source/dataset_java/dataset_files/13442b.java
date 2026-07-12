public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    Map<Character, Long> map = test.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    System.out.println("A: " + (map.get('A') + map.get('a')));
		
    System.out.println("O: " + (map.get('O') + map.get('o')));
		
    System.out.println("Space: " + map.get(' '));
		
    System.out.println("Dot: " + map.get('.'));
		

	}


}