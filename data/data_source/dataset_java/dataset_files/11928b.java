public class GPTCloneBench  {

 static int[] createArray(int size)
 {
	
    int[] result = new int[size];
		
    int left = 0;
		
    int right = size - 1;
		
    int counter = 0;
		
    while (left < right)
     {
		
        result[left] = counter;
			
        result[right] = counter;
			
        left++;
			
        right--;
			
        counter++;
			
    
		}
    if (left == right)
     {
		
        result[left] = counter;
			
    
		}
    return result;
		

	}


}