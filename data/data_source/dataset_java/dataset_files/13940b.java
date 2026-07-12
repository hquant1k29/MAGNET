public class GPTCloneBench  {

public static void main (String...args)  {
	
    System.out.print("Enter the String: ");
		
    String line = new Scanner (System.in).next();
		
    Map<Character, Integer> freq = new TreeMap<>();
		
    for (char c : line.toCharArray())
        freq.put(c, freq.getOrDefault(c, 0) + 1);
		
    freq.forEach((k, v) -> System.out.print(k));
		

	}


}