public class GPTCloneBench  {

 public static int singleNumber (int[] nums) {
	
  Set<Integer> unique = new HashSet<>();
		
  List<Integer> temp = new ArrayList<>();
		
  for (int num : nums) {
		
     if ( unique.contains(num)) {
			
       temp.add(num);
				
     
			}
     else
       unique.add (num);
			
   
		}
   unique.removeAll(temp);
		
  return unique.iterator().next();
		

	}


}