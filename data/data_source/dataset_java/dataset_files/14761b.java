public class GPTCloneBench  {

 public int loneSum (int a, int b, int c)  {
	
    if (a == b)  {
		
        return (b == c ? 0 : c);
			
    
		} else  {
		
        return (a == c ? b : (b == c ? a : a + b + c));
			
    
		}

	}


}