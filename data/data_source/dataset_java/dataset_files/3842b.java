public class GPTCloneBench  {

public static void main (String args [])  {
	
    int i;
		
    int largestSize = 4;
		
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    int large [] = Arrays.copyOf (array, largestSize);
		
    int lowest = large [0];
		
    int lowestIndex = 0;
		
    for (int j = 1;
		
    j < large.length;
		 ++ j)  {
		
        if (lowest < large [j])  {
			
            lowest = large [j];
				
            lowestIndex = j;
				
        
			}
    
		}
    for (i = large.length;
		 i < array.length;
		 i ++)  {
		
        if (lowest > array [i])  {
			
            large [lowestIndex] = array [i];
				
            lowest = large [0];
				
            lowestIndex = 0;
				
            for (int j = 1;
				
            j < large.length;
				 ++ j)  {
				
                if (lowest < large [j])  {
					
                    lowest = large [j];
						
                    lowestIndex = j;
						
                
					}
            
				}
        
			}
    
		}
    for (int j = 0;
		
    j < large.length;
		 j ++)  {
		
        System.out.println ("Smallest 5 : " + large [j]);
			
    
		}
    System.out.println ();
		
    System.out.println ("Smallest is: " + getLowest (large));
		

	}


}