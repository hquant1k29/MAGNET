public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] values = new int[N];
		
    for (int i = 0;
		 i < N;
		 i++)
        values[i]=i;
		
    Random rand = new Random();
		
    int rIdx, rVal;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        rIdx = rand.nextInt(N);
			
        rVal = values[rIdx];
			
        values[rIdx] = values[i];
			
        values[i] = rVal;
			
    
		}

	}


}