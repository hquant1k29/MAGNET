public class GPTCloneBench  {

 public static void shuffleArray (int [] array)  {
	
    List < Integer > list = new ArrayList < > ();
		
    for (int i : array)  {
		
        list.add (i);
			
    
		}
    Collections.shuffle (list);
		
    int[] newArray = list.stream().mapToInt(Integer::intValue).toArray();
		
    for (int i = 0;
		
    i < list.size ();
		 i ++)  {
		
        array[i] = newArray[i];
			
    
		}

	}


}