public class GPTCloneBench  {

public static void main(String[] args)  {
	
    BinaryTreeWithoutRecursion<Integer> ls = new BinaryTreeWithoutRecursion<>();
		
    int[] arr =  {
		1, 2, 3, 4, 5, 6, 7
		};
    for (int num : arr) ls.insert(num);
		
    ls.inOrderPrint();
		

	}


}