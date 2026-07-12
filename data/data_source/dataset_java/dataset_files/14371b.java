public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "The quick brown fox jumped over the lazy dog.";
		
    long[] count = str.chars().mapToObj(c -> Character.toLowerCase((char)c)).filter(c -> List.of('a', 'o', ' ', '.').contains(c)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    System.out.printf("A: %d\nO: %d\nSpace: %d\nDot: %d", count.get('a'), count.get('o'), count.get(' '), count.get('.'));
		

	}


}