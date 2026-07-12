public class GPTCloneBench  {

 public static void main (String args [])  {
	
    Scanner inp = new Scanner (System.in);
		
    String str = inp.nextLine ();
		
    int[] arr = new int[str.length()];
		
    Set < Character > charSet = new HashSet < Character >();
		    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        charSet.add(str.charAt(i));
			
    
		}
    for (Character c: charSet)  {
		
        int freq = 0;
			
        for (int j = 0;
			 j < str.length();
			 j++)  {
			
            if (c == str.charAt(j)) freq++;
				
        
			}
        System.out.println("Frequency of " + c + "  is:   " + freq);
			
    
		}

	}


}