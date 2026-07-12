public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    CodilityTest o_tc = new CodilityTest ();
		
    int [] x =  {
		1, 2, - 3, 4, - 5, - 11, - 2, 3, - 4, 5
		};
    int [] y = new int [0];
		
    o_tc.setInput (x);
		
    int count = o_tc.getNumNegatives (x);
		
    System.out.println (count);
		
    CodilityTest o_tc1 = new CodilityTest ();
		
    int numNegatives = o_tc1.getNumNegatives (y);
		
    System.out.println (numNegatives);
		

	}


}