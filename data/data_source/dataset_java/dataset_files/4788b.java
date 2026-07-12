public class GPTCloneBench  {

public static int solution (Integer num)  {
	
    String binary = Integer.toBinaryString (num);
		
    String [] spaces = binary.split ("1");
		
    String bigSpace = "";
		
    for (int i = 0;
		 
    i < (binary.endsWith ("1") ? spaces.length : spaces.length - 1);
		 i ++)  {
		
        if (spaces [i].contains ("0") && spaces [i].length () > bigSpace.length ()) bigSpace = spaces [i];
			
    
		}
    return bigSpace.length ();
		

	}


}