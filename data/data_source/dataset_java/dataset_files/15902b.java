public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    Arrays.sort(arr);
		 
    int c = 0;
		
    int[] ret = new int[arr.length];
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if (i == 0 || arr[i] > arr[i - 1])  {
			
            ret[c] = arr[i];
				
            c++;
				
        
			}
    
		}
    return Arrays.copyOf(ret, c);
		

	}


}