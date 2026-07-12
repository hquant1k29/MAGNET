public class GPTCloneBench  {

 
public static void shuffle(Object[] a)  {
	
    for (int i = a.length - 1;
		 i >= 0;
		 i--)  {
		
        int j = (int) Math.floor(Math.random() * (i + 1));
			
        Object temp = a[i];
			
        a[i] = a[j];
			
        a[j] = temp;
			
    
		}

	}


}