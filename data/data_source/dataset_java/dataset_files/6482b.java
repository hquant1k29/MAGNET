public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	 
   CodilityTest obj = new CodilityTest ();
		
   int [] arr1 =  {
		1, 2, - 3, 4, - 5, - 11, - 2, 3, - 4, 5
		};
   int [] arr2 = new int [0];
		
   int count = 0;
		
   
   for (int i = 0;
		 i < arr1.length;
		 i++)  {
		
      int val = obj.getOutput (arr1[i]);
			 
      if (val > 0) count++;
			
   
		}
   System.out.println (count);
		
   
   CodilityTest obj1 = new CodilityTest ();
		
   obj1.setInput (arr2);
		
   obj1.getOutput (arr2);
		

	}


}