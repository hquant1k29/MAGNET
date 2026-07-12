public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int [] value = new int[N];
		
    for (int k = 0;
		 k < value.length;
		 k++) 
        value[k] = k;
		
    Random rand_gen = new Random();
		
    int r_index, r_value;
		
    for (int k = 0;
		 k < value.length;
		 k++)  {
		
        r_index = rand_gen.nextInt(value.length);
			
        r_value = value[r_index];
			
        value[r_index] = value[k];
			
        value[k] = r_value;
			
    
		}

	}


}