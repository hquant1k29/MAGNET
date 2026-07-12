public class GPTCloneBench  {

 public static void main(String[] args)  {
	
        HashMap<Character, Integer> hm = new HashMap<>();
		
        System.out.println("Enter an String:");
		
        Scanner sc = new Scanner(System.in);
		
        String s1 = sc.nextLine();
		
 
        for (int i = 0;
		 i < s1.length();
		 i ++)  {
		
            Integer count = hm.get(s1.charAt(i));
			
            if (count == null)  {
			
                hm.put(s1.charAt(i), 1);
				
            
			} else  {
			
                count++;
				
                hm.put(s1.charAt(i), count);
				
            
			}
        
		}
        System.out.println("The Characters are:" + hm);
		

	}


}