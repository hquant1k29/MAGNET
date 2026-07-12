public class GPTCloneBench  {

public static int [] removeDuplicates (int [] arr)  {
	
    int len = arr.length;
		
    Set<Integer> seen = new HashSet<>();
		
    int totalItems = 0;
		
    for (int i = 0;
		 i < len;
		 i++) {
		
        boolean check = seen.add(arr[i]);
			
        if (check == true) {
			
            totalItems++;
				
        
			}
    
		}
    int [] ret = new int [totalItems];
		
    int c = 0;
		
    for (int i = 0;
		 i < len;
		 i++)  {
		
        if (seen.contains(arr[i]))  {
			
            ret[c] = arr[i];
				
            c++;
				
        
			}
    
		}
    return ret;
		

	}


}