public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    int index;
		
    Object temp;
		
    Random random = new Random();
		
    for (int i = a.length - 1;
		 i > 0;
		 i--)  {
		
        index = random.nextInt(i + 1);
			
        temp = a[index];
			
        a[index] = a[i];
			
        a[i] = temp;
			
    
		}

	}


}