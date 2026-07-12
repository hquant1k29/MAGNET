public class GPTCloneBench  {

private static int solution (int N)  {
	
    int result = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    String [] zeroArrays = binaryStr.split ("1");
		
    System.out.println (binaryStr);
		    for (String zeroArray : zeroArrays)  {
		
        if (zeroArray.length() > result) 
            result = zeroArray.length();
			
    
		}    return result;
		

	}


}