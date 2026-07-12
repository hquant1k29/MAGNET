public class GPTCloneBench  {

private static int fact(int n, int depth) {
	
    int output;
		
    String spaces = String.join("", Collections.nCopies(depth, " "));
		
    System.out.println(spaces + "fact("+n+")");
		
    if(n==1) {
		
        System.out.println(spaces + "Return : 1");
			
        return 1;
			
    
		}
    output = fact(n-1, depth+1) * n;
		
    return output;
		 

	}


}