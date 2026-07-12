public class GPTCloneBench  {

 public static void main (String args [])  {
	
    int largestSize = 4;
		
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    int[] large = new int[largestSize];
		
    int smallest = Integer.MAX_VALUE;
		
    int smallestIndex = 0;
		    for (int i = 0;
		 i < array.length;
		 ++i)  {
		
        if (smallest > array[i])  {
			
            smallest = array[i];
				
            smallestIndex = i;
				
        
			}
    
		}    large[0] = smallest;
		    int j = 1;
		
    while (j < large.length && j + smallestIndex < array.length)  {
		
        // largest elements are in descending order
        large[j] = array[j + smallestIndex];
			
        j++;
			
    
		}    for (int k = 0;
		 k < large.length;
		 ++k)  {
		
        System.out.println("Largest " + (k + 1) + ": " + large[k]);
			
    
		}
    System.out.println();
		
    System.out.println("Largest is: " + getHighest(large));
		

	}


}