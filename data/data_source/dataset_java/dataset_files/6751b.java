public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] variable = new int[N];
		
    for (int j = 0;
		 j < variable.length;
		 ++j)
        variable[j] = j;
		
    Random random_process = new Random();
		
    int random_id, random_item;
		
    for (int j = 0;
		 j < variable.length;
		 ++j)  {
		
        random_id = random_process.nextInt(variable.length);
			
        random_item = variable[random_id];
			
        variable[random_id] = variable[j];
			
        variable[j] = random_item;
			
    
		}

	}


}