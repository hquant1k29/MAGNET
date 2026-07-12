public class GPTCloneBench  {

 long pow (long a, int b)  {
	
    if (b == 0) 
        return 1;
		
    
    if (b == 1) 
        return a;
		    long c = 1;
		
    for (int i = 0;
		 i < b;
		 i++)
        c *= a;
		      return c;
		

	}


}