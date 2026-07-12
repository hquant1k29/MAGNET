public class GPTCloneBench  {

public static void countString (String str, char searchItem)  {
	
    String total = "";
		
    for (int i = 0;
		
    i < str.length ();
		 i ++)  {
		
        if (str.charAt (i) == searchItem) total += str.charAt (i) + "\n";
			
    
		}
    System.out.println (total + "\nFrequency of " + searchItem + " is " + total.length () + " in string " + str);
		

	}


}