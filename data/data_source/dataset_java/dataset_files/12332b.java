public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    if (a == null || b == null) return false;
		 
    int[] array = new int[128];
		 
    for (char c : a.toCharArray())  {
		
        array[c]++;
			
    
		}
    for (char c : b.toCharArray())  {
		
        array[c]--;
			
        if (array[c] < 0) return false;
			
    
		}
    return true;
		

	}


}