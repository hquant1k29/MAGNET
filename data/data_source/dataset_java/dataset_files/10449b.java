public class GPTCloneBench  {

 public static void main(String[] args) 
 {
	 
    BitSet set = new BitSet(101);
		 
    for (int i= 0;
		 i<=100;
		 i++)  {
		
        set.set(i,true);
			 
    
		}
    System.out.println(set.toString().substring(1));
		 

	}


}