public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int[][][] arr = new int[9][9][9];
		
    scan:
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        for (int j = 0;
			 j < arr[i].length;
			 j++)  {
			
            for (int k = 0;
				 k < arr[i][j].length;
				 k++)  {
				
                if (condition1)  {
					
                    System.out.println ("Breaking from Loop K and J");
						
                    break scan;
						
                
					}
                if (condition2)  {
					
                    System.out.println ("Breaking from Loop K, J and I");
						
                    i = j = k = 10;
						
                    break;
						
                
					}
            
				}
        
			}
    
		}
    System.out.println ("End of I , J , K");
		

	}


}