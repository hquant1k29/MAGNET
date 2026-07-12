public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    int[] counts = new int[256];
		
    for (char c : s.toCharArray())  {
		
        counts[c]++;
			
    
		}
    IntStream.range(0, 256).forEach(i ->  {
		
        if (counts[i] > 0) System.out.println(counts[i] + " (for " + (char) i + " )");
			
    
		});
		

	}


}