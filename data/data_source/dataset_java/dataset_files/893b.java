public class GPTCloneBench  {

private static int solution (int N)  {
	
    int gap = 0;
		
    String octalStr = Integer.toOctalString (N);
		
    String [] zeroArrays = octalStr.split ("1");
		
    System.out.println (Arrays.toString (zeroArrays));
		
    for (String zeroArray : zeroArrays)  {
		
        gap = zeroArray.length () > gap ? zeroArray.length () : gap;
			
    
		}
    return gap;
		

	}


}