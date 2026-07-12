public class GPTCloneBench  {

public static int solution (Integer number)  {
	
    String binary = Integer.toBinaryString (number);
		
    String [] gaps = binary.split ("1");
		
    String biggestGap = "";
		
    for (int i = 0;
		 i < gaps.length;
		 i ++)  {
		
        if (gaps [i].contains ("0") && gaps [i].length () > biggestGap.length () && i != gaps.length-1) biggestGap = gaps [i];
			
    
		}
    return biggestGap.length ();
		

	}


}