public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int[] noDupes = new int[arr.length];
		 
    int currIdx = 0;
		
    boolean notUnique;
		
    for (int j = 0;
		 j < arr.length;
		 j++)  {
		
        notUnique = false;
			
        for (int i = 0;
			 i < currIdx;
			 i++)  {
			
            if (arr[j] == noDupes[i])  {
				
                notUnique = true;
					
                break;
					
            
				}
        
			}
        if (!notUnique)  {
			
            noDupes[currIdx++] = arr[j];
				
        
			}
    
		}
    return Arrays.copyOf(noDupes, currIdx);
		

	}


}