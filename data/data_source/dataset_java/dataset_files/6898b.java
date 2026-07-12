public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    char [] values =  {
		'a', 'b', 'c', 'd'
		}; 
    int n = values.length;
		 
    int r = 2;
		 
    int i [] = new int [r];
		 
    for (int j = 0;
		 j < Math.pow (n, r);
		 j ++)  {
		 
        int rc = 0;
			 
        while (rc < r)  {
			 
            System.out.print (values [i [rc]] + " ");
				 
            rc ++;
				 
        
			} 
        System.out.println ();
			 
        int k = r - 1;
			 
        while(k >= 0) {
			 
            if(i[k] == n-1) {
				
                i[k] = 0;
					 
                k--;
					
            
				}
            else  {
				 
                i[k]++;
					
                for(int m = k+1;
					 m < r;
					 m++) {
					
                    i[m] = 0;
						
                
					}
                break;
					
            
				}
        
			}
     
		}

	}


}