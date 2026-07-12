public class GPTCloneBench  {

 long pow (long a, int b)  {
	
    if (b == 0) 
        return 1;
		    long c = a;
		
    for (int i = 1;
		 i < b;
		 i++) 
        c *= a;
		      return c;
		

	}


}