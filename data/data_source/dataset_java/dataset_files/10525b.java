public class GPTCloneBench  {

 public static void main (String[] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    List<Integer> list = new ArrayList<Integer>(10);
		
    for (int i = 0;
		 i < 10;
		 i++)  {
		
            int num = sc.nextInt();
			
            list.add(num);
			
        
		}
    Collections.shuffle(list, new Random(System.currentTimeMillis()));
		
    for (int j = 0;
		 j < 10;
		 j++)  {
		
        System.out.println(list.get(j));
			
    
		}
	}


}