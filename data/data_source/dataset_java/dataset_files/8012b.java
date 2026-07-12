public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    ThreadLocalRandom rand = ThreadLocalRandom.current();
		
    for (int i = a.length - 1;
		 i > 0;
		 i--)  {
		
        int index = rand.nextInt(i + 1);
			
        Object tmp = a[index];
			
        a[index] = a[i];
			
        a[i] = tmp;
			
    
		}

	}


}