public class GPTCloneBench  {

  public static void main(String[] args) 
 {
	 
    BitSet set = new BitSet();
		 
    for (int i= 0;
		 i<=100;
		 i++)  {
		
        set.set(i,true);
			 
    
		}
    System.out.println(set.toString().substring(1, set.toString().length() -1));
		 

	} 


}