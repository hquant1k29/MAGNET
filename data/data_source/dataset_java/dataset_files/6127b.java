public class GPTCloneBench  {

public static void main (String args [])  {
	
    int i;
		
    int largestSize = 4;
		
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    int large [] = Arrays.copyOf (array, largestSize);
		
    int smallest = large [0];
		
    int smallestIndex = 0;
		
    for (i = 1;
		
    i < large.length;
		 ++ i)  {
		
        if (smallest > large [i])  {
			
            smallest = large [i];
				
            smallestIndex = i;
				
        
			}
    
		}
    for (int j = large.length;
		 j < array.length;
		 j ++)  {
		
        if (smallest < array [j])  {
			
            large [smallestIndex] = array [j];
				
            int newSmallest = large [0];
				
            int newSmallestIndex = 0;
				
            for (i = 1;
				
            i < large.length;
				 ++ i)  {
				
                if (newSmallest > large [i])  {
					
                    newSmallest = large [i];
						
                    newSmallestIndex = i;
						
                
					}
            
				}
            smallest = newSmallest;
				
            smallestIndex = newSmallestIndex;
				
        
			}
    
		}
    for (int k = 0;
		
    k < large.length;
		 k ++)  {
		
        System.out.println ("Largest 5 : " + large [k]);
			
    
		}
    System.out.println ();
		
    System.out.println ("Largest is: " + getHighest (large));
		

	}


}