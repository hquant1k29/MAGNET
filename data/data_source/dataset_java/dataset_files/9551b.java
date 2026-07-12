public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
 	for (int i = a.length - 1;
		 i > 0;
		 i--)  {
		
	      int index = (int) (Math.random() * (i + 1));
			
	      Object temp = a[index];
			
	      a[index] = a[i];
			
	      a[i] = temp;
			
 	
		}

	}


}