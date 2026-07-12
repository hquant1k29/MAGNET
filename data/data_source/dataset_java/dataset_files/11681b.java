public class GPTCloneBench  {

 public static boolean contains(String a, String b)  {
	
    int[] frequencyA = new int[128];
		
    int[] frequencyB = new int[128];
		    for (int i = 0;
		 i < a.length();
		 i++)  {
		
        frequencyA[a.charAt(i)]++;
			
    
		}
    for (int i = 0;
		 i < b.length();
		 i++)  {
		
        frequencyB[b.charAt(i)]++;
			
    
		}    boolean status = true;
		
    for (int i = 0;
		 i < 128;
		 i++)  {
		
        if (frequencyA[i] > frequencyB[i])
            status = false;
			
    
		}
    return status;
		

	}


}