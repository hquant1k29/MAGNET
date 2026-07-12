public class GPTCloneBench  {

public static void main (String [] args)  {
	
    char [] values =  {
		'a', 'b', 'c', 'd'
		};
    int r = 2;
		
    int [] i = new int [r];
		
    for(int j = 0;
		 j < Math.pow(values.length, r);
		 j ++)  {
		
        for(int rc = 0;
			 rc < r;
			 rc++)  {
			
            System.out.print (values [i [rc]] + " ");
				
            i[rc] = (i[rc] < values.length - 1) ? i[rc] + 1 : 0;
				
        
			}
        System.out.println ();
			
    
		}

	}


}