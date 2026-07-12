public class GPTCloneBench  {

public static int[] removeDuplicates(int[] arr)  {
	
    Set<Integer> set = new HashSet<Integer>();
		
    for(int num: arr) {
		
        set.add(num);
			
    
		}
    int[] ret = new int[set.size()];
		
    int i = 0;
		
    for(int num: set) {
		
        ret[i++] = num;
			
    
		}
    return ret;
		

	}


}