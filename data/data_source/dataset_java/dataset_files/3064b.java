public class GPTCloneBench  {

public static String sequenceNums (int [] arr)  {
	
    String endVal = "";
		
    StringBuilder builder = new StringBuilder ();
		
    if (arr.length == 0) return builder.toString ();
		
    int startVal = arr [0], finalVal = arr [0];
		
    for (int value : arr) if (value - finalVal <= 1) finalVal = value;
		
    else  {
		
        appendRange (builder, startVal, finalVal);
			
        startVal = finalVal = value;
			
    
		}
    appendRange (builder, startVal, finalVal);
		
    return builder.substring (1);
		

	}


}