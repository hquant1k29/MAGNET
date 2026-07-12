public class GPTCloneBench  {

public static void main (String[] args)  {
	
    int[][] nums =  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int val = 1;
		
    for (int i = 0;
		 i < nums.length;
		 i ++)
        val *= nums[i][i];
		
    System.out.println ("Val: " + val);
		

	}


}