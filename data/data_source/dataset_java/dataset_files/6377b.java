public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
     Random rand = new Random();
		 
     for (int i = 0;
		 i < a.length;
		 i++)  {
		 
        int j = (int) (rand.nextDouble() * a.length - i + i);
			 
        Object temp = a[i];
			 
        a[i] = a[j];
			 
        a[j] = temp;
			 
    
		}

	}


}