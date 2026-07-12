public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    for (int i = 0;
		 i < a.length-1;
		 i++)  {
		
        for (int j = i+1;
			 j < a.length;
			 j++)  {
			
            if (Math.random() < 0.5)  {
				
                Object temp = a[i];
					
                a[i] = a[j];
					
                a[j] = temp;
					
            
				}
        
			}
    
		}

	}


}