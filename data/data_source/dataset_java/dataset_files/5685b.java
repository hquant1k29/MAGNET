public class GPTCloneBench  {

public static void shuffleArray (int [] array)  {
	
    Map < Integer, Integer > map = new HashMap < > ();
		
    for (int i : array)  {
		
        map.put (i, i);
			
    
		}
    List < Integer > list = new ArrayList < > (map.values ());
		
    Collections.shuffle (list);
		
    for (int i = 0;
		
    i < list.size ();
		 i ++)  {
		
        array [i] = list.get (i);
			
    
		}

	}


}