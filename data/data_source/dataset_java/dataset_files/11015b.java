public class GPTCloneBench  {

public static void main(String[] args)  {
	
    List<List<String>> table = new ArrayList<>();
		
    table.add(Arrays.asList("Asia, Europe, Africa"));
		
    table.add(Arrays.asList("Teacher, Engineer"));
		
    table.add(Arrays.asList("Apple, Samsung"));
		
    table.add(Arrays.asList("Lisa, Peter"));
		
    for (List<String> row : table)  {
		
        for (String s : row)  {
			
            System.out.print(s + " ");
				
        
			}
        System.out.println();
			
    
		}

	}


}