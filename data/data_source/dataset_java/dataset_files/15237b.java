public class GPTCloneBench  {

 public static boolean contains (String a, String b)  {
	
    int[] charCountA = new int[128];
		
    int[] charCountB = new int[128];
		
    
    for(int i=0;
		 i<a.length();
		 i++)  {
		
        charCountA[a.charAt(i)]++;
			
    
		}
    for(int i=0;
		 i<b.length();
		 i++)  {
		
        charCountB[b.charAt(i)]++;
			
     
		}    boolean status = true;
		
    for(int i=0;
		 i<128;
		 i++)  {
		
        if (charCountA[i] > charCountB[i])
            status = false;
			
    
		}
    return status;
		

	}


}