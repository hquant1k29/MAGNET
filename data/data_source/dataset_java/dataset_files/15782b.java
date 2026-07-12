public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String test = "The quick brown fox jumps over the lazy dog.";
		
    int[] counts =  {
		0, 0, 0, 0
		}; // A, O, Space, Dot
    test.chars().forEach(ch ->  {
		
        if (ch == 'a' || ch == 'A') counts[0]++;
			
        if (ch == 'o' || ch =='O') counts[1]++;
			
        if (ch == ' ') counts[2]++;
			
        if (ch == '.') counts[3]++;
			
    
		});
		
    System.out.printf ("%s%d%n%s%d%n%s%d%n%s%d", "A: ", counts[0], "O: ", counts[1], "Space: ", counts[2], "Dot: ", counts[3]);
		

	}


}