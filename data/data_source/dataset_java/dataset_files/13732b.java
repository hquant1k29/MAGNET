public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    Map<Character, Integer> countMap = test.chars().boxed().collect(Collectors.toMap(k -> Character.valueOf((char) k.intValue()), v -> 1, Integer::sum));
		
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countMap.get('A')+countMap.get('a'), "O: ", countMap.get('O')+countMap.get('o'), "Space: ", countMap.get(' '), "Dot: ", countMap.get('.'));
		

	}


}