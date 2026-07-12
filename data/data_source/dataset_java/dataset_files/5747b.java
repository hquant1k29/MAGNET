public class GPTCloneBench  {

private static int solution (int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    String [] zeroArrays = binaryStr.split ("1");
		
    String [] oneArrays = binaryStr.split("0");
		
    System.out.println (Arrays.toString (zeroArrays) + Arrays.toString (oneArrays));
		
    for (String zeroArray : zeroArrays)  {
		
        gap = zeroArray.length () > gap ? zeroArray.length () : gap;
			
    
		}
    for (String oneArray : oneArrays)  {
		
        gap = oneArray.length () > gap ? oneArray.length () : gap;
			
    
		}
    return gap;
		

	}


}