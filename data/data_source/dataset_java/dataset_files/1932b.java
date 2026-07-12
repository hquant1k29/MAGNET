public class GPTCloneBench  {

private static int solution (int N)  {
	
    int gap = 0;
		
    String binaryStr = Integer.toBinaryString (N);
		
    String [] oneArrays = binaryStr.split ("0");
		
    System.out.println (Arrays.toString (oneArrays));
		
    for (String oneArray : oneArrays)  {
		
        gap = oneArray.length () > gap ? oneArray.length () : gap;
			
    
		}
    return gap;
		

	}


}