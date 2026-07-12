public class GPTCloneBench  {

 public static int singleNumber(int[] nums)  {
	
    List<Integer> list = new ArrayList<Integer>();
		
    for(int n:nums) {
		
        if(list.contains(n))
            list.remove(new Integer(n));
			
        else
            list.add(n);
			
    
		}
    return list.get(0);
		

	}


}