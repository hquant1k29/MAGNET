public class GPTCloneBench  {

public static void shuffleArray (int [] array)  {
	
    if (random == null) random = new Random ();
		
    int count = array.length;
		
    for (int i = count;
		
    i > 0;
		 i --)  {
		
        swap (array, i - 1, random.nextInt (i));
			
    
		}

	}


}