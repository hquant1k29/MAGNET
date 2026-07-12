public class GPTCloneBench  {

public static int solution (Integer num)  {
	
    String binary = Integer.toBinaryString (num);
		
    String [] holes = binary.split ("1");
		
    String largestHole = "";
		
    for (int i = 0;
		 
    i < (binary.endsWith ("1") ? holes.length : holes.length - 1);
		 i ++)  {
		
        if (holes [i].contains ("0") && holes [i].length () > largestHole.length ()) largestHole = holes [i];
			
    
		}
    return largestHole.length ();
		

	}


}