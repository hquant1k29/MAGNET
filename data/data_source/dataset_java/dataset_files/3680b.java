public class GPTCloneBench  {

public static void main (String args []) throws Exception  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("enter size of the array");
		
    int arraySize = Integer.parseInt (br.readLine ());
		
    int array [] = new int [arraySize];
		
    for (int index = 0;
		 
    index < arraySize;
		 index ++)  {
		
        System.out.println ("enter a element");
			
        int element = Integer.parseInt (br.readLine ());
			
        array [index] = element;
			
    
		}
    for (int index = 0;
		
    index < arraySize;
		 index ++)  {
		
        for (int jIndex = 0;
			
        jIndex < arraySize - 1;
			 jIndex ++)  {
			
            if (array [jIndex] > array [jIndex + 1])  {
				
                int tempValue = array [jIndex];
					
                array [jIndex] = array [jIndex + 1];
					
                array [jIndex + 1] = tempValue;
					
            
				}
        
			}
    
		}
    int bIndex = 0;
		
    array [bIndex] = array [0];
		
    for (int index = 1;
		 
    index < arraySize;
		 index ++)  {
		
        if (array [bIndex] != array [index])  {
			
            bIndex ++;
				
            array [bIndex] = array [index];
				
        
			}
    
		}
    for (int index = 0;
		
    index <= bIndex;
		 index ++)  {
		
        System.out.println (array [index]);
			
    
		}

	}


}