public class GPTCloneBench  {

public static void main(String[] args) {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    List<Character> chars = new ArrayList<>();
		
    for (char c : test.toCharArray())
        chars.add(c);
		
    System.out.println("A: "+Collections.frequency(chars, 'A')+Collections.frequency(chars, 'a'));
		
    System.out.println("O: "+Collections.frequency(chars, 'O')+Collections.frequency(chars, 'o'));
		
    System.out.println("Space: "+Collections.frequency(chars, ' '));
		
    System.out.println("Dot: "+Collections.frequency(chars, '.'));
		

	}


}