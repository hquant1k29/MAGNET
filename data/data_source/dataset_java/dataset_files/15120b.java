public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    SecureRandom rnd = new SecureRandom();
		
    for (int i = a.length;
		 i > 1;
		 i--)  {
		
        int idx = rnd.nextInt(i);
			
        Object tmp = a[idx];
			
        a[idx] = a[i-1];
			
        a[i-1] = tmp;
			
    
		}

	}


}