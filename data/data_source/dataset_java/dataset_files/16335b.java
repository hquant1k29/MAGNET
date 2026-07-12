public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    Random rnd = ThreadLocalRandom.current();
		
    for (int i = a.length;
		 i > 0;
		 i--)  {
		
        int index = rnd.nextInt(i);
			
        Object temp = a[index];
			
        a[index] = a[i - 1];
			
        a[i - 1] = temp;
			
    
		}

	}


}