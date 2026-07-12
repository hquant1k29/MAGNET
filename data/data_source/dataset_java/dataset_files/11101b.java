public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "The quick brown fox jumped over the lazy dog.";
		
    Map<Character, Integer> map = new HashMap<>();
		
    for (char ch : str.toCharArray())  {
		
        map.put(ch, map.getOrDefault(ch, 0) + 1);
			
    
		}
    System.out.printf ("A: %d\nO: %d\nSpace: %d\nDot: %d", map.getOrDefault('a', 0)+map.getOrDefault('A', 0), map.getOrDefault('o', 0)+map.getOrDefault('O', 0), map.getOrDefault(' ', 0), map.getOrDefault('.', 0));
		

	}


}