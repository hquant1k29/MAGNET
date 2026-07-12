public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length == 0 || populations.length == 0 || countries.length != populations.length)  {
		
        return;
			
    
		}
    int longestCountry = Arrays.stream (countries).map (String :: toString).mapToInt (String :: length).max ().getAsInt ();
		
    int longestPop = Arrays.stream (populations).mapToObj (Integer :: toString).mapToInt (String :: length).max ().getAsInt ();
		
    int i = 0;
		
    while (i < countries.length)  {
		
        System.out.printf ("%-" + longestCountry + "s | %" + longestPop + "d%n", countries [i], populations [i]);
			
        i++;
			
    
		}

	}


}