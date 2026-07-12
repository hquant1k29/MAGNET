public class GPTCloneBench  {

public static int mode(int[][] arr)  {
	
    List<Integer> list = new ArrayList<Integer>();
		
    int i = 0;
		
    while (i < arr.length)  {
		
        int j = 0;
			
        while (j < arr[i].length)  {
			
            list.add(arr[i][j]);
				
            j++;
				
        
			}
        i++;
			
    
		}
    int[] vector = new int[list.size()];
		
    for (int k = 0;
		
    k < vector.length;
		 k++)  {
		
        vector[k] = list.get(k);
			
    
		}

	}


}