public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [][] count = new int[10][2];
		 
    int [] sortedNums = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers[y]/digit) % 10;
			 
        count[x][0] ++;
			 
        count[x][1] = addToBucket(count[x][1], numbers[y]);
			 
    
		} 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int[count[x][0]];
			 
        for (int k = 0;
			 
        k <count[x][0];
			 k++) bucket[k] = count[x][1];
			 
        count[x][0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < count[x][0];
			 y++)  {
			
            sortedNums[k] = count[x][1];
				
            k++;
				 
        
			} 
    
		}
    return sortedNums;
		

	}


}