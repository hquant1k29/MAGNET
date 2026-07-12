public class GPTCloneBench  {

  public static void main(String[] args) 
 {
	 
    BitSet set = new BitSet(101);
		 
    set.clear(0,100);
		 
    set.set(1,101);
		 
    System.out.println(set.toString().substring(1, set.toString().length() -1));
		 

	} 


}