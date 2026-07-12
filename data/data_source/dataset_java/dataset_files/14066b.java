public class GPTCloneBench  {

public static int[] MaxNumber(String[] arr)  {
	
    java.util.Arrays.sort(arr);
		
    int[] result = new int[arr.length];
		
    int count = 1;
		
    int j = 0;
		
    for(int i=1;
		 i<arr.length;
		 i++) {
		
        if(!arr[i].equals(arr[i - 1])) {
			
            result[j] = count;
				
            j++;
				
            count = 1;
				
        
			} else  {
			
            count++;
				
        
			}
    
		}
    result[j] = count;
		
    return java.util.Arrays.copyOf(result, j + 1);
		

	}


}