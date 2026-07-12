public class GPTCloneBench  {

 static void shuffleArray (int [] ar)   {
	
    java.util.Random rng = java.util.concurrent.ThreadLocalRandom.current();
		
    for (int i = ar.length - 1;
		 i > 0;
		 i--)   {
		
        int index = rng.nextInt(i+1);
			
        int temp = ar[index];
			
        ar[index] = ar[i];
			
        ar[i] = temp;
			
    
		}

	}


}