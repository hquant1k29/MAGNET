public class GPTCloneBench  {

public static int[] MaxNumber(String[] arr)  {
	
    java.util.Arrays.sort(arr);
		
    int[] result = new int[arr.length];
		
    int index = 0;
		
    int count = 1;
		
    for (int i = 1;
		 i < arr.length;
		 i++)  {
		
        if (!arr[i].equals(arr[i - 1]))  {
			
            result[index++] = count;
				
            count = 1;
				
        
			} else  {
			
            count++;
				
        
			}
    
		}
    result[index] = count;
		
    return java.util.Arrays.copyOf(result, index + 1);
		

	}


}