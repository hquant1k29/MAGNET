public class GPTCloneBench  {

public static void main(String args[])  {
	
    int i;
		
    int minIndex;
		
    int maximumSize = 4;
		
    int array[] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    int topValues[] = Arrays.copyOf(array, maximumSize);
		
    int smallestValue = topValues[0];
		
    minIndex = 0;
		
    for (i = 0;
		 i < topValues.length;
		 i++)  {
		
        if (smallestValue > topValues[i])  {
			
            smallestValue = topValues[i];
				
            minIndex = i;
				
        
			}
    
		}
    for (int j = topValues.length;
		 j < array.length;
		 j++)  {
		
        if (smallestValue < array[j])  {
			
            topValues[minIndex] = array[j];
				
            smallestValue = topValues[0];
				
            minIndex = 0;
				
            for (i = 1;
				 i < topValues.length;
				 i++)  {
				
                if (smallestValue > topValues[i])  {
					
                    smallestValue = topValues[i];
						
                    minIndex = i;
						
                
					}
            
				}
        
			}
    
		}
    for (i = 0;
		 i < topValues.length;
		 i++)  {
		
        System.out.println("Largest " + (i + 1) + ": " + topValues[i]);
			
    
		}
    System.out.println();
		
    System.out.println("Largest is: " + getHighest(topValues));
		

	}


}