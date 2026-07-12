public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    for (int i = 0;
		 i < 16;
		 ++i)  {
		
        if (((i >> 0) & 1) > 0) System.out.print("A");
			
        if (((i >> 1) & 1) > 0) System.out.print("B");
			
        if (((i >> 2) & 1) > 0) System.out.print("C");
			
        if (((i >> 3) & 1) > 0) System.out.print("D");
			
        System.out.println("");
			
    
		}

	}


}