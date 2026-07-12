public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    for (int i = 0;
		 i < a.length;
		 i++)  {
		
        Object temp = a[i];
			
        int randomIndex = (int)(Math.random() * a.length);
			
        a[i] = a[randomIndex];
			
        a[randomIndex] = temp;
			
    
		}

	}


}