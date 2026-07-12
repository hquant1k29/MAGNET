public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [] [] nums = new int[10] [2];
		 
    int [] sortedArray = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers [y]/digit) % 10;
			 
        nums [x] [0] ++;
			 
        nums [x] [1] = addToBucket(nums [x] [1], numbers [y]);
			 
    
		} 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int[nums [x] [0]];
			 
        for (int k = 0;
			 
        k < nums [x] [0];
			 k++) bucket [k] = nums [x] [1];
			
        nums [x] [0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < nums [x] [0];
			 y++)  {
			
            sortedArray [k] = nums [x] [1];
				
            k++;
				 
        
			} 
    
		}
    return sortedArray;
		

	}


}