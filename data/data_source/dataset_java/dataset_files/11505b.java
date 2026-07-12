public class GPTCloneBench  {

 public static int [] removeDuplicates (int [] arr)  {
	
    int end = arr.length;
		
    HashSet<Integer> set = new HashSet<>(end);
		
    for (int i = 0;
		 i < end;
		 i++)  {
		
        set.add(arr[i]);
			
    
		}
    int[] whitelist = new int[set.size()];
		
    int j = 0;
		
    for (Integer x : set)  {
		
        whitelist[j] = x;
			 
        j++;
			
    
		}
    return whitelist;
		

	}


}