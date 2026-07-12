public class GPTCloneBench  {

public static void countString (String str, char searchKey)  {
	
    String count = "";
		
    for (int k = 0;
		
    k < str.length ();
		 k ++)  {
		
        if (str.charAt (k) == searchKey) count += str.charAt (k) + "\n";
			
    
		}
    System.out.println (count + "\nNumber of Occurrence of " + searchKey + " is " + count.length () + " in string " + str);
		

	}


}