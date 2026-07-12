public class GPTCloneBench  {

public static boolean contains (String input1, String input2)  {
	
    int stringDifference = input1.length () - input2.length ();
		
    while (input1.length () > 0)  {
		
        input2 = input2.replace (input1.substring (0, 1), "");
			
        input1 = input1.replace (input1.substring (0, 1), "");
			
        if (stringDifference != input1.length () - input2.length ()) return false;
			
    
		}
    return true;
		

	}


}