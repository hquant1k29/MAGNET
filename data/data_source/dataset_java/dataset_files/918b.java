public class GPTCloneBench  {

public static void main (String args [])  {
	
    Scanner sc = new Scanner (System.in);
		
    String inputString = sc.nextLine ();
		
    List < Character > characterList = new ArrayList < Character > ();
		
    for (int i = 0;
		
    i < inputString.length ();
		 i ++)  {
		
        characterList.add (inputString.charAt (i));
			
    
		}
    for (int i = 0;
		
    i < inputString.length ();
		 i ++)  {
		
        int characterCount = Collections.frequency (characterList, inputString.charAt (i));
			
        System.out.println ("Frequency of " + inputString.charAt (i) + "  is:   " + characterCount);
			
    
		}

	}


}