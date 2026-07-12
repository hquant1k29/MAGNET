public class GPTCloneBench  {

public static void shuffle(Object[] a)  {
	
    Random rand = new Random();
		
    for (int i = 0;
		 i < a.length;
		 i++)  {
		
        int randomIndex = rand.nextInt(a.length);
			
        Object temp = a[randomIndex];
			
        a[randomIndex] = a[i];
			
        a[i] = temp;
			
    
		}

	}


}