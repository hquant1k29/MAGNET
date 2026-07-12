public class GPTCloneBench  {

 public static void shuffle (Object [] a)  {
	
    Random rand = new Random();
		
    int shuffles = a.length * 2;
		
    for (int i = 0;
		 i < shuffles;
		 i++)  {
		
        int firstIndex = rand.nextInt(a.length);
			
        int secondIndex = rand.nextInt(a.length);
			
        Object temp = a[firstIndex];
			
        a[firstIndex] = a[secondIndex];
			
        a[secondIndex] = temp;
			
    
		}

	}


}