public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
	for (int i= a.length;
		 i > 0;
		i--)  {
		
		Random num = new Random();
			
		int index = num.nextInt(i);
			
		Object temp = a[i];
			
		a[i] = a[index];
			
		a[index] = temp;
			
	
		}

	}


}