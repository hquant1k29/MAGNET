public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [][] elements =  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int product = 1;
		
    for (int i = 0;
		 i < elements.length;
		 i ++)
        product *= elements [i] [i];
		
    System.out.println ("Product: " + product);
		

	}


}