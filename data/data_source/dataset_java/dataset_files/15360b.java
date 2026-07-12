public class GPTCloneBench  {

  public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String [] gaps = binary.split ("1");
		
    int longestGap = 0;
		
    for (String gap : gaps)  {
		
        if (gap.contains ("0") && gap.length () > longestGap) longestGap = gap.length ();
			
    
		}
    return longestGap;
		

	}


}