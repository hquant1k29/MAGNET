public class GPTCloneBench  {

public int loneSum (int a, int b, int c)  {
	
    return a == b ? (b == c ? 0 : c) 
           : (a == c ? b : (b == c ? a : a + b + c));
		

	}


}