public class GPTCloneBench  {

public static int [] removeDuplicates (int [] arr)  {
	
    Set<Integer> set = new HashSet<>();
		
    int totalItems = 0;
		
    for (int i = 0;
		
    i < arr.length;
		 ++ i)  {
		
        if (! set.contains(arr[i]))  {
			
            set.add(arr[i]);
				
            totalItems ++;
				
        
			}
    
		}
    int [] ret = new int [totalItems];
		
    int c = 0;
		
    for (int i: set)  {
		
            ret [c ++] = i;
			
    
		}
    return ret;
		

	}


}