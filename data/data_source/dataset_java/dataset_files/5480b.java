public class GPTCloneBench  {

public static int mode (int [][] arr)  {
	
    ArrayList<Integer> list = new ArrayList<Integer> ();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        for (int j = 0;
			 j < arr[i].length;
			 j++)
            list.add(arr[i][j]);
			
    
		}
    Integer [] vector = list.toArray (new Integer [list.size ()]);
		
    for (int i = 0;
		
    i < vector.length;
		 i++)  {
		
        vector[i] = list.get (i);
			
    
		}

	}


}