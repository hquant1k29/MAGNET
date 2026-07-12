public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    Integer i = 1;
		
    while (i <= 7)  {
		
        ls.insert(i++);
			
    
		}
    ls.inOrderPrint();
		

	}


}