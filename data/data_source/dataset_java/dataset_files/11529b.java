public class GPTCloneBench  {

public static int[] MaxNumber(String[] arr)  {
	
    java.util.Arrays.sort(arr);
		
    int [] result= new int[arr.length];
		
    int current = 1;
		
    int currentIndex = 0;
		
    for (int i = 1;
		 i < arr.length;
		 i++)  {
		
        if (!arr[i].equals(arr[i - 1]))  {
			
            result[currentIndex++] = current;
				
            current = 1;
				
        
			} else  {
			
            current++;
				
        
			}
    
		}
    result[currentIndex] = current;
		
    return java.util.Arrays.copyOf(result, currentIndex + 1);
		

	}


}