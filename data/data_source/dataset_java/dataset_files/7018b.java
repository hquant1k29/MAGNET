public class GPTCloneBench  {

 public static void main (String [] args) throws Exception {
	 
    CodilityTest ct = new CodilityTest ();
		
    int[] arr =  {
		1,2,-3,4,-5,-11,-2,3,-4,5
		};
    int[] arr2 = new int[0];
		
    int count = 0;
		
    for(int i=0;
		 i<arr.length;
		i++) {
		
        ct.setInput(arr[i]);
			
        int val = ct.getOutput(arr[i]);
			 
        if (val > 0) count++;
			
    
		}
    System.out.println(count);
		
    CodilityTest ct2 = new CodilityTest();
		
    ct2.getOutput(arr2);
		

	}


}