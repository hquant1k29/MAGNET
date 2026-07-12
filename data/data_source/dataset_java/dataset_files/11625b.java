public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int countA = 0, countO = 0, countSpace = 0, countDot = 0;
		
    Map<Character, Integer> countMap = new HashMap<>();
		
    for (char c : test.toLowerCase().toCharArray()) countMap.put(c, countMap.getOrDefault(c, 0) + 1);
		
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", countMap.get('a'), "O: ", countMap.get('o'), "Space: ", countMap.get(' '), "Dot: ", countMap.get('.'));
		

	}


}