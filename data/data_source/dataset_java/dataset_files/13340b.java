public class GPTCloneBench  {

 public static int [] removeDuplicates (int [] arr)  {
	    int end = arr.length;
		
    Set<Integer> sett = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < end;
		 i++)  {
		
        sett.add(arr[i]);
			
    
		}
    int[] whitelist = new int[arr.length - sett.size()];
		
    int j = 0;
		
    for (Integer x : sett)  {
		
        whitelist[j] = x;
			 
        j++;
			
    
		}
    return whitelist;
		

	}


}