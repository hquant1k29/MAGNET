public class GPTCloneBench  {

public static void shuffleArray (int [] array)  {
	
    Set < Integer > set = new HashSet < > ();
		
    for (int i : array)  {
		
        set.add (i);
			
    
		}
    List < Integer > list = new ArrayList < > (set);
		
    Collections.shuffle (list);
		
    for (int i = 0;
		
    i < list.size ();
		 i ++)  {
		
        array [i] = list.get (i);
			
    
		}

	}


}