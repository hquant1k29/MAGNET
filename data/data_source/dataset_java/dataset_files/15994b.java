public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    IntStream.range(1, 8).forEach(ls::insert);
		
    ls.inOrderPrint();
		

	}


}