public class GPTCloneBench  {

public static void main(String[] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7)).forEach(ls::insert);
		
    ls.inOrderPrint();
		

	}


}