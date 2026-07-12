public class GPTCloneBench  {

 public static int [] sort (int [] numbers, int digit)  {
	 
    if (numbers == null || digit <= 0) return numbers;
		 
    int [] [] frequecyTable = new int[10] [2];
		 
    int [] sortedArray = new int[numbers.length];
		 
    int x, y = 0;
		 
    for (y = 0;
		 y < numbers.length;
		 y++)  {
		
        x = (numbers [y]/digit) % 10;
			 
        frequecyTable [x] [0] ++;
			 
        frequecyTable [x] [1] = addToBucket(frequecyTable [x] [1], numbers [y]);
			 
    
		}
    for (x = 0;
		 x < 10;
		 x++)  {
		
        int [] bucket = new int[frequecyTable [x] [0]];
			 
        for (int k = 0;
			 
        k < frequecyTable [x] [0];
			 k++) bucket [k] = frequecyTable [x] [1];
			
        frequecyTable [x] [0] = sort(bucket, digit/10);
			 
    
		} 
    int k = 0;
		 
    for (x = 0;
		 x < 10;
		 x++)  {
		
        for (y = 0;
			 y < frequecyTable [x] [0];
			 y++)  {
			
            sortedArray [k] = frequecyTable [x] [1];
				
            k++;
				
        
			} 
    
		}
    return sortedArray;
		

	}


}