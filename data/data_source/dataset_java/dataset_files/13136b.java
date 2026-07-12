public class GPTCloneBench  {

public static int[] MaxNumber(String[] arr)  {
	
    java.util.Arrays.sort(arr);
		
    int[] result = new int[arr.length];
		
    int j = 0;
		
    int count = 1;
		
    for (int i = 1;
		 i < arr.length;
		 i++)  {
		
        if (arr[i].equals(arr[i - 1]))  {
			
            count++;
				
        
			} else  {
			
            result[j++] = count;
				
            count = 1;
				
        
			}
    
		}
    result[j] = count;
		
    return java.util.Arrays.copyOf(result, j + 1);
		

	}


}