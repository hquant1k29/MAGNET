public class GPTCloneBench  {

 public int loneSum (int a, int b, int c)  {
	
    return (a != b && a != c ? a : 0) +
           (b != a && b != c ? b : 0) +
           (c != a && c != b ? c : 0);
		

	}


}