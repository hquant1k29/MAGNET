public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [][] numFrequencies = new int[10][1];
		 
    int [] sortedNumArray = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers[y]/digit) % 10;
			 
        numFrequencies[x][0] ++;
			 
        numFrequencies[x][1] = addToBucket(numFrequencies[x][1], numbers[y]);
			 
    
		} 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int[numFrequencies[x][0]];
			 
        for (int k = 0;
			 
        k <numFrequencies[x][0];
			 k++) bucket[k] = numFrequencies[x][1];
			 
        numFrequencies[x][0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < numFrequencies[x][0];
			 y++)  {
			
            sortedNumArray[k] = numFrequencies[x][1];
				
            k++;
				 
        
			} 
    
		}
    return sortedNumArray;
		

	}


}