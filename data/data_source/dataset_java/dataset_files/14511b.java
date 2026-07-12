public class GPTCloneBench  {

 public int loneSum (int a, int b, int c)  {
	
    return (a == b && b == c) ? 0 
           : (a != b && b != c && a != c) ? a + b + c 
           : (a == b) ? c 
           : (a == c) ? b 
           : a;
		

	}


}