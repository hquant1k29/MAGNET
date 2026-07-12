public class GPTCloneBench  {

public static int [] [] getRows (int i, int j, int [] [] array)  {
	
    int [] [] another = new int [j - i + 1] [];
		
    for (int k = 0;
		 k < another.length;
		 k ++)  {
		
        int count = 0;
			
        while (i <= j)  {
			
            another [k] = array [i];
				
            i ++;
				
            count++;
				
        
			}
        if (count < another.length)
            k--;
			
    
		}
    return another;
		

	}


}