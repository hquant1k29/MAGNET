public class GPTCloneBench  {

 public static void main (String args [])  {
	
    Scanner inp = new Scanner (System.in);
		
    String str = inp.nextLine ();
		
    Set < Character > charSet = new HashSet < Character >();
		
    List < Integer > freqList = new ArrayList < Integer >();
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
        freqList.add(freq);
			
    
		}
    for (int i = 0;
		 i < charSet.size();
		 i++)  {
		
        System.out.println("Frequency of " + (char)charSet.toArray()[i] + "  is:   " + (int)freqList.toArray()[i]);
			
    
		}

	}


}