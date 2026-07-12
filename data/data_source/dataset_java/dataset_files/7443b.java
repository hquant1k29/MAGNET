public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int [] nums = new int [N];
		
    for (int i = 0;
		
    i < nums.length;
		 ++ i)  {
		
        nums [i] = i;
			
    
		}
    int index1, index2, temp;
		 
    for (int i = nums.length-1;
		 i > 0;
		 i--)  
     {
		 
        index1 = (int)(Math.random() * i);
			 
        index2 = (int)(Math.random() * i);
			 
        temp = nums[index1];
			 
        nums[index1] = nums[index2];
			 
        nums[index2] = temp;
			 
    
		} 

	}


}