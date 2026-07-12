public class GPTCloneBench  {

public static void main(String... args)  {
	
    TreeMap<String,String> treeMap = new TreeMap<String,String>();
		
    treeMap.put("continent", "Asia, Europe, Africa");
		
    treeMap.put("profession", "Teacher, Engineer");
		
    treeMap.put("brand", "Apple, Samsung");
		
    treeMap.put("Name","Lisa, Peter");
		
    System.out.println("Enter Key Value to Fetch Value  ");
		 
    Scanner inputKey=new Scanner(System.in);
		
    String keyValue=inputKey.nextLine().trim().toLowerCase();
		
    System.out.println("Values: "+ treeMap.get(keyValue));
		

	}


}