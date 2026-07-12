public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [][] arr =  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int res = 1;
		
    for (int idx = 0;
		 idx < arr.length;
		 idx ++)
        res *= arr [idx][idx];
		
    System.out.println ("Res: " + res);
		

	}


}