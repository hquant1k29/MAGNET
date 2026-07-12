public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    for (int i = 1;
		 i <= 7;
		 i++)  {
		
        ls.insert(i);
			
    
		}
    ls.inOrderPrint();
		

	}


}