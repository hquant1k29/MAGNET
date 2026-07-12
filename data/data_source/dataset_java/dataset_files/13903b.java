public class GPTCloneBench  {

 public static void main(String[] args) 
 {
	 
   BitSet set = new BitSet(101);
		
    for (int i= 0;
		 i<=100;
		 i++)  {
		
        set.clear(i);
			 
    
		}
    set.set(1,101);
		 
    System.out.println(set);
		 

	} 


}