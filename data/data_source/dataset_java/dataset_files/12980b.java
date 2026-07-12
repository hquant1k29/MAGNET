public class GPTCloneBench  {

public static void main(String... args)  {
	
    LinkedHashMap<String,String> hmap = new LinkedHashMap<String,String>();
		
    hmap.put("continent", "Asia, Europe, Africa");
		
    hmap.put("profession", "Teacher, Engineer");
		
    hmap.put("brand", "Apple, Samsung");
		
    hmap.put("Name","Lisa, Peter");
		
    System.out.println("Enter Key Value to Fetch Value  ");
		 
    Scanner inputKey=new Scanner(System.in);
		
    String keyValue=inputKey.nextLine().trim().toLowerCase();
		
    System.out.println("Values: "+ hmap.get(keyValue));
		

	}


}