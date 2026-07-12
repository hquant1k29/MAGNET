public class GPTCloneBench  {

public static void main(String... args)  {
	
    Hashtable<String,String> hashtable = new Hashtable<String,String>();
		
    hashtable.put("continent", "Asia, Europe, Africa");
		
    hashtable.put("profession", "Teacher, Engineer");
		
    hashtable.put("brand", "Apple, Samsung");
		
    hashtable.put("Name","Lisa, Peter");
		
    System.out.println("Enter Key Value to Fetch Value  ");
		 
    Scanner inputKey=new Scanner(System.in);
		
    String keyValue=inputKey.nextLine().trim().toLowerCase();
		
    System.out.println("Values: "+ hashtable.get(keyValue));
		

	}


}