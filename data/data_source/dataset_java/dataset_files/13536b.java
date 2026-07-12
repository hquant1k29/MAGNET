public class GPTCloneBench  {

public static boolean contains(String a, String b)  {
	
    HashMap<Character, Integer> countCharsA = new HashMap<>();
		
    for(char c : a.toCharArray())
        countCharsA.put(c, countCharsA.getOrDefault(c, 0) + 1);
		
    HashMap<Character, Integer> countCharsB = new HashMap<>();
		
    for(char c : b.toCharArray())
        countCharsB.put(c, countCharsB.getOrDefault(c, 0) + 1);
		
    return countCharsA.entrySet().stream()
        .allMatch(e -> e.getValue() <= countCharsB.getOrDefault(e.getKey(), 0));
		

	}


}