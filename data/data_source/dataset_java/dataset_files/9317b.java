public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [][] frequencies = new int[10][3];
		 
    int [] sortedNum = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers[y]/digit) % 10;
			 
        frequencies[x][2] ++;
			 
        frequencies[x][1] = addToBucket(frequencies[x][1], numbers[y]);
			 
    
		} 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int[frequencies[x][2]];
			 
        for (int k = 0;
			 
        k < frequencies[x][2];
			 k++) bucket[k] = frequencies[x][1];
			 
        frequencies[x][0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < frequencies[x][2];
			 y++)  {
			
            sortedNum[k] = frequencies[x][1];
				
            k++;
				 
        
			} 
    
		}
    return sortedNum;
		

	}


}