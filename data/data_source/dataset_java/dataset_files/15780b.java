public class GPTCloneBench  {

 public static void main (String args [])   {
	
    ArrayList<Integer> list = new ArrayList<Integer>(10);
		 
    for (int i = 0;
		 i < 10;
		 i++)  {
		
        int randomNumber = ThreadLocalRandom.current().nextInt(0, 10);
			 
        list.add(randomNumber);
			 
    
		}
    Collections.shuffle(list);
		
    for (int j = 0;
		 j < 10;
		 j++)  {
		
        System.out.println(list.get(j));
			 
    
		}

	}


}