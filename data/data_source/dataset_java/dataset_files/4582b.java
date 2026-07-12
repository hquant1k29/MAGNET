public class GPTCloneBench  {

public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String [] sections = binary.split ("1");
		
    String maxGap = "";
		
    for (int i = 0;
		 
 i < (binary.endsWith ("1") ? sections.length : sections.length - 1);
		 i ++)  {
		
        if (sections [i].contains ("0") && sections [i].length () > maxGap.length ()) maxGap = sections [i];
			
    
		}
    return maxGap.length ();
		

	}


}