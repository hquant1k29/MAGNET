public class GPTCloneBench  {

public static void countString (String str, char searchKey)  {
	
    String count = "";
		
    for (int j = 0;
		
    j < str.length ();
		 j ++)  {
		
        if (str.charAt (j) == searchKey) count += str.charAt (j) + "\n";
			
    
		}
    System.out.println (count + "\nNumber of Occurrences of " + searchKey + " is " + count.length () + " in string " + str);
		

	}


}