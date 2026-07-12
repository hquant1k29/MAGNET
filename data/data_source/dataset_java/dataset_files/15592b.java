public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    LinkedHashSet<Integer> set = new LinkedHashSet<>();
		
    int[] ret = new int[arr.length];
		
    int c = 0;
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if(!set.contains(arr[i]))  {
			 
            set.add(arr[i]);
				 
            ret[c] = arr[i];
				
            c++;
				
        
			}
    
		}
    return Arrays.copyOf(ret, c);
		

	}


}