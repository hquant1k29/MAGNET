public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] nums = new int [N];
		
    for (int i = 0;
		
    i < nums.length;
		 ++ i)  {
		
        nums [i] = i;
			
    
		}
    int randomIndex;
		
    for (int i = 0;
		
    i < nums.length;
		 ++ i)  {
		
        randomIndex = (int)(Math.random() * nums.length);
			
        int temp = nums [randomIndex];
			
        nums [randomIndex] = nums [i];
			
        nums [i] = temp;
			
    
		}

	}


}