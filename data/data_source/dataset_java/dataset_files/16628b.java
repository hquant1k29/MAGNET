public class GPTCloneBench  {

 public static void main (String args [])  {
	
    Random random = new Random();
		
    ArrayList<Integer> list = new ArrayList<Integer>(10);
		
    for (int i = 0;
		 i < 10;
		 i++)  {
		 
        list.add(Random.nextInt());
			 
    
		}
    Collections.shuffle(list);
		
    for (int j = 0;
		 j < 10;
		 j++)  {
		
        System.out.println(list.get(j));
			
    
		} 

	}


}