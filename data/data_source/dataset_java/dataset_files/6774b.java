public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [] [] frequencyTable = new int[10][3];
		 
    int [] sortedArray = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers[y]/digit) % 10;
			 
        frequencyTable[x][2] ++;
			 
        frequencyTable[x][1] = addToBucket(frequencyTable[x][1], numbers[y]);
			 
    
		} 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int [frequencyTable[x][2]];
			 
        for (int k = 0;
			 
        k <frequencyTable [x][2];
			 k++) bucket[k] = frequencyTable[x][1];
			 
        frequencyTable[x][0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < frequencyTable[x][2];
			 y++)  {
			
            sortedArray[k] = frequencyTable[x][1];
				
            k++;
				 
        
			} 
    
		}
    return sortedArray;
		

	}


}