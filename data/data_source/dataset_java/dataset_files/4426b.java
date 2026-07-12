public class GPTCloneBench  {

 static void shuffleArray (int [] ar)   {
	
    ThreadLocalRandom tlr = ThreadLocalRandom.current();
		
    for (int i = ar.length - 1;
		 i > 0;
		 i--)   {
		
        int index = tlr.nextInt(i+1);
			
        int temp = ar[index];
			
        ar[index] = ar[i];
			
        ar[i] = temp;
			
    
		}

	}


}