public class GPTCloneBench  {

public static void main (String [] args)  {
	
    char [] arr =  {
		'a', 'b', 'c', 'd'
		};
    int size = arr.length;
		
    int r = 2;
		
    int [] index = new int [r];
		
    for(int j = 0;
		 j < Math.pow (size, r);
		 j++)  {
		
        for(int rc = 0;
			 rc < r;
			 rc++)  {
			
            System.out.print (arr [index [rc]] + " ");
				
            if (index [rc] < size - 1)  {
				
                index [rc]++;
					
                break;
					
            
				} else  {
				
                index [rc] = 0;
					
            
				}
        
			}
        System.out.println();
			
    
		}

	}


}