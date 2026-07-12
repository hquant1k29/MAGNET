public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase ();
		
    int[] ar = new int[26];
		
    for (int i = 0;
		 i < str.length();
		 i++) {
		
        int j = str.charAt(i) - 'a';
			
        ar[j] = (ar[j] > 0) ? ar[j] + 1 : 1;
			
    
		}    // Print duplicated characters
    for (int i = 0;
		 i < ar.length;
		 i++)  {
		
        if (ar[i] > 1)  {
			
            char c = (char) (97 + i);
				
            System.out.println("'" + c + "' comes " + ar[i] + " times.");
				
        
			}
    
		}

	}


}