public class GPTCloneBench  {

public static void countString (String str, char searchKey)  {
	
    String count = "";
		
    for (int i = 0;
		
    i < str.length ();
		 i ++)  {
		
        if (str.charAt (i) == searchKey) count += str.charAt (i) + "\n";
			
    
		}
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count.length () + " in string " + str);
		
    System.out.println("The occurences in the string are: " + count);
		

	}


}