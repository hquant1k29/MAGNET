public class GPTCloneBench  {

 public static int mode(int[][] arr)  {
	
    List<Integer> list = new ArrayList<>();
		
    for(int i=0;
		 i<arr.length;
		 i++)  {
		
        for(int j=0;
			 j<arr[i].length;
			 j++)  {
			
            if(!list.contains(arr[i][j]))  {
				
                list.add(arr[i][j]);
					
            
				}
        
			}
    
		}
    int[] counts = new int[list.size()];
		
    int mostFrequent = 0;
		
    int mode = 0;
		
    int highestFrequency = 0;
		
    for(int i=0;
		 i<arr.length;
		 i++)  {
		
        for(int j=0;
			 j<arr[i].length;
			 j++)  {
			
            mostFrequent = list.indexOf(arr[i][j]);
				
            counts[mostFrequent]++;
				            if(counts[mostFrequent] > highestFrequency)  {
				
                highestFrequency = counts[mostFrequent];
					
                mode = arr[i][j];
					
            
				}
        
			}
    
		}
    return mode;
		

	}


}