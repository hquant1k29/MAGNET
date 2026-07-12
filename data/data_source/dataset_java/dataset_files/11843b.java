public class GPTCloneBench  {

public static void main(String[] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    for (int num = 1;
		 num <= 7;
		 num++) ls.insert(num);
		
    ls.inOrderPrint();
		

	}


}