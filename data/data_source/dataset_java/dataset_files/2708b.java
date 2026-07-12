public class GPTCloneBench  {

public static int [] GetMaxNumber (String [] arr)  {
	
    int [] NumArray = new int [11];
		
    int indexCounter = 1;
		
    int j = 0;
		
    int k = 0;
		
    for (int i = 0;
		 i < arr.length - 1;
		 i ++)  {
		
        if (arr [i].equals (arr [i + 1]))  {
			
            indexCounter ++;
				
        
			} else  {
			
            NumArray [j] = indexCounter;
				
            j ++;
				
            indexCounter = 1;
				
        
			}
    
		}
    NumArray [j] = indexCounter;
		
    return NumArray;
		

	}


}