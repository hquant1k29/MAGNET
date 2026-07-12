public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumped over the lazy dog.";
		
    int[] count = new int[128];
		
    for (char c : test.toCharArray()) count[(int) c]++;
		
    System.out.printf("%s%d%n%s%d%n%s%d%n%s%d", "A: ", count['a'] + count['A'], "O: ", count['o'] + count['O'], "Space: ", count[' '], "Dot: ", count['.']);
		

	}


}