public class GPTCloneBench  {

 public static String sequenceNums (int [] nums)  {
	
    List<String> list = new ArrayList<>();
		
    for(int num : nums)  {
		
        list.add(String.valueOf(num));
			
    
		}
    return String.join("-", list);
		

	}


}