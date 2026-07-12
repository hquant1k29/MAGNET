public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    IntStream.rangeClosed(1, 7).forEach(ls::insert);
		
    ls.inOrderPrint();
		

	}


}