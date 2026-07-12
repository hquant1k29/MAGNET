public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int[] ints =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int key = 4;
		
    for (int i : ints) System.out.println((i <= key ? "B" : "C") + " = " + i);
		

	}


}