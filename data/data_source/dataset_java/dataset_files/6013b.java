public class GPTCloneBench  {

public static void main (String... args)  {
	 
    List<List<Integer>> array = new ArrayList<>();
		 
    Scanner input = new Scanner (System.in);
		 
    System.out.print ("Enter n:");
		 
    int n = input.nextInt();
		 
    System.out.print ("Enter m:");
		 
    int m = input.nextInt();
		 
    System.out.print ("Enter the values:");
		 
    for (int i = 0;
		 i < n;
		 i++)  {
		 
        List<Integer> list = new ArrayList<>();
			 
        array.add(list);
			 
        for (int j = 0;
			 j < m;
			 j++)  {
			 
            list.add(input.nextInt());
				
        
			}
    
		} 
    System.out.println("Result:");
		 
    System.out.println(array);
		

	}


}