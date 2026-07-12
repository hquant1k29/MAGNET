public class GPTCloneBench  {

public static void main(String [] args) {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int [] counts = new int[127];
		
    for(char c: test.toCharArray()) counts[c]++;
		 
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", (counts['a'] + counts['A']), "O: ", (counts['o'] + counts['O']), "Space: ", counts[' '], "Dot: ", counts['.']);
		

	}


}