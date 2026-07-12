public class GPTCloneBench  {

public void sort (int [] input)  {
	
     for (int i = 0;
		 i < input.length - 1;
		 i ++)  {
		
         int nxtVal = input[i+1];
			
         int j = i;
			
         while (j > 0 && input[j-1] > nxtVal)  {
			
             input[j] = input[j-1];
				
             j--;
				
         
			}
         input[j] = nxtVal;
			
     
		}
     System.out.println("Medium sorting is done and the result is :");
		
     for (int i : input)  {
		
         System.out.print(i + ",");
			
     
		}

	}


}