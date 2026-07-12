public class GPTCloneBench  {

public static int mode (int [] [] arr)  {
	
    Set < Integer > set = new HashSet < Integer > ();
		
    for (int i = 0;
		
    i < arr.length;
		 i ++)  {
		
        for (int j = 0;
			
        j < arr [i].length;
			 j ++)  {
			
            set.add (arr [i] [j]);
				
        
			}
    
		}
    int [] vector = new int [set.size ()];
		
    int index = 0;
		
        Iterator < Integer > iterator = set.iterator ();
		
    while (iterator.hasNext ())  {
		
        vector [index] = iterator.next ();
			
        index ++;
			
    
		}

	}


}