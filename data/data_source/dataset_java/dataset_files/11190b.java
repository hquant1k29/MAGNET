public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int [] data = new int[N];
		
    for (int idx = 0;
		 idx < data.length;
		 ++ idx)
        data[idx] = idx;
		
    Random rng = new Random();
		
    for (int idx = 0;
		 idx < data.length;
		 ++ idx)  {
		
        int randomPos = rng.nextInt(data.length);
			
        int swapValue = data[randomPos];
			
        data[randomPos] = data[idx];
			
        data[idx] = swapValue;
			
    
		}

	}


}