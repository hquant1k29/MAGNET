public class GPTCloneBench  {

public static String shuffle(String text)  {
	
    int n = text.length();
		
    int[] permutation = new Random().ints(0, n).distinct().limit(n).toArray();
		
    StringBuilder shuffled = new StringBuilder(n);
		
    for (int i : permutation)  {
		
        shuffled.append(text.charAt(i));
			
    
		}
    return shuffled.toString();
		

	}


}