public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    Scanner sc = new Scanner (System.in);
		
    ArrayList<Integer> list = new ArrayList<>();
		
    for (int i = 0;
		 i < 10;
		 i++)  {
		
        list.add(sc.nextInt());
			
    
		}
    Collections.shuffle(list, new SecureRandom());
		
    for (int j = 0;
		 j < 10;
		 j++)  {
		
        System.out.println(list.get(j));
			 
    
		}
  

	}


}