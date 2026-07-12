public class GPTCloneBench  {

 public int loneSum (int a, int b, int c)  {
	
    return a != b && a != c ? b != c ? a + b + c : a + b 
           : a != c ? a + c : a != b ? a + b : a;
		

	}


}