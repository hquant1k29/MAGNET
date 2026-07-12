public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase ();
		
    int[] ar = new int[26];
		
    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        int j = str.charAt(i) - 'a';
			
        if(ar[j] == 0)  {
			
            ar[j] = 1;
				
        
			} else  {
			
            ar[j]++;
				
        
			}
    
		}
    // Print duplicates in the string
    for (int i = 0;
		 i < ar.length;
		 i++)  {
		
        if (ar[i] > 1)  {
			
            char c = (char)(i + 97);
				
            System.out.println("'" + c + "' comes " + ar[i] + " times.");
				
        
			}
    
		}

	}


}