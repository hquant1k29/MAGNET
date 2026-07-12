public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    List<Integer> list = new ArrayList<Integer>(10);
		
    for (int i = 0;
		 i < 10;
		 i++)
        list.add(sc.nextInt());
		
    Collections.shuffle(list, new Random());
		
    for (int i = 0;
		 i < 10;
		 i++)
        System.out.println(list.get(i));
	}


}