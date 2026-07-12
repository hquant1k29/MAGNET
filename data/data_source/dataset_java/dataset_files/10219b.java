public class GPTCloneBench  {

 public static int[] removeDuplicates(int[] arr)  {
	
    int[] ret = new int[arr.length];
		
    int count = 0;
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        if (Arrays.stream(ret).noneMatch(e -> e == arr[i]))  {
			
            ret[count] = arr[i];
				
            count++;
				
        
			}
    
		}
    return Arrays.copyOfRange(ret, 0, count);
		

	}


}