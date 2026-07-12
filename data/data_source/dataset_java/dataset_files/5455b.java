public class GPTCloneBench  {

public static void shuffle (int [] array)  {
	
    if (random == null) random = new Random ();
		
    int count = array.length;
		
    while(count > 1)  {
		
        swap (array, --count, random.nextInt (count));
			
    
		}

	}


}