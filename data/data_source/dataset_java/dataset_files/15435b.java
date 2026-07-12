public class GPTCloneBench  {

 public static void main(String[] args) 
 {
	 
	    List<List<Integer>> array = new ArrayList<List<Integer>>();
		 
	  
	    int n, m;
		 
	    Scanner scanner = new Scanner(System.in);
		 
	  
	    System.out.print("Enter the value of n: ");
		 
	    n = scanner.nextInt();
		 
	  
	    System.out.print("Enter the value of m: ");
		 
	    m = scanner.nextInt();
		 
	  
	    int i, j;
		 
	    System.out.print("Enter the int values: ");
		 
	    for (i = 0;
		 i < n;
		 i++)  {
		 
	  
		List<Integer> list = new ArrayList<Integer>();
			 
		for (j = 0;
			 j < m;
			 j++) 
		    list.add(scanner.nextInt());
			 
		array.add(list);
			 
	    
		} 
	  
	    System.out.println("Result");
		 
	    System.out.println(array);
		 

	}


}