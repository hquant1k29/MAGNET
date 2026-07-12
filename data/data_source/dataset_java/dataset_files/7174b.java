public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	    for(int i=0;
		 i<a.length;
		 i++)  {
		
    	Random rand = new Random();
			
    	int randomIndex = rand.nextInt(a.length);
			
    	Object temp = a[randomIndex];
			
    	a[randomIndex] = a[i];
			
    	a[i] = temp;
			
    
		}

	}


}