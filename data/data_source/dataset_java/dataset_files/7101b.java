public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [] [] digitFrequency = new int[10] [2];
		 
    int [] sortedIntArray = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers[y]/digit) % 10;
			 
        digitFrequency[x][0] ++;
			 
        digitFrequency[x][1] = addToBucket(digitFrequency[x][1], numbers[y]);
			 
    
		} 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int[digitFrequency[x][0]];
			 
        for (int k = 0;
			 
        k < digitFrequency[x][0];
			 k++) bucket[k] = digitFrequency[x][1];
			 
        digitFrequency[x][0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < digitFrequency[x][0];
			 y++)  {
			
            sortedIntArray[k] = digitFrequency[x][1];
				
            k++;
				 
        
			} 
    
		}
    return sortedIntArray;
		

	}


}