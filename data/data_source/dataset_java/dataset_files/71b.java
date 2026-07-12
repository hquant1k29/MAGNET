public class GPTCloneBench  {

public static void main (String args []) throws Exception  {
	
    BufferedReader reader = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("enter size of the array");
		
    int length = Integer.parseInt (reader.readLine ());
		
    int array [] = new int [length];
		
    for (int i = 0;
		
    i < length;
		 i ++)  {
		
        System.out.println ("enter a element");
			
        int element = Integer.parseInt (reader.readLine ());
			
        array [i] = element;
			
    
		}
    for (int i = 0;
		
    i < length;
		 i ++)  {
		
        for (int j = 0;
			
        j < length - 1;
			 j ++)  {
			
            if (array [j] > array [j + 1])  {
				
                int temp = array [j];
					
                array [j] = array [j + 1];
					
                array [j + 1] = temp;
					
            
				}
        
			}
    
		}
    int b = 0;
		
    array [b] = array [0];
		
    for (int i = 1;
		
    i < length;
		 i ++)  {
		
        if (array [b] != array [i])  {
			
            b ++;
				
            array [b] = array [i];
				
        
			}
    
		}
    for (int i = 0;
		
    i <= b;
		 i ++)  {
		
        System.out.println (array [i]);
			
    
		}

	}


}