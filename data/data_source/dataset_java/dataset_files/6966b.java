public class GPTCloneBench  {

 public static void main(String... args) {
	
	    List<List<Integer>> array = new ArrayList<List<Integer>>();
		
	    Scanner scanner = new Scanner(System.in);
		
	    System.out.println("Enter n:");
		
	    int n = scanner.nextInt();
		
	    System.out.println("Enter m:");
		
	    int m = scanner.nextInt();
		
	 
	  for(int i = 0;
		 i < n;
		 i++) {
		
	    List<Integer> list = new ArrayList<Integer>();
			
	    array.add(list);
			
	    for(int j = 0;
			 j < m;
			 j++) {
			
		System.out.println("Enter an integer value of position [" + i + ", " + j +"]:");
				
		list.add(scanner.nextInt());
				
	    
			}
	  
		}
	 
	  System.out.println("Result:");
		
	  System.out.println(array);
	}


}