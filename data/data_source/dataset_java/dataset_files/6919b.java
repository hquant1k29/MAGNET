public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    HashMap<String,Integer> map = new LinkedHashMap <String, Integer> ();
		 
    for(String s : "House, House, House, Dog, Dog, Dog, Dog".split(", ")) {
		
        if(map.containsKey(s)) 
            map.put(s,  map.get(s) + 1);
			 
        else
            map.put(s,1);
			
    
		}
    Object[] arr=map.keySet().toArray();
		
    List<Integer> values=new ArrayList<Integer>(map.values());
		
    System.out.println("Output = "+arr[0]+", "+arr[1]);
		
    System.out.println("Values = "+values);
		

	}


}