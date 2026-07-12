public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String jsonString = "[" + "  {
		\"lon\": 0.001, \"lat\": 0.001, \"desc\": \"test\"
		}," + "  {
		\"lon\": 0.002, \"lat\": 0.001, \"desc\": \"test3\"
		}," + "  {
		\"lon\": 0.002, \"lat\": 0.005, \"desc\": \"test4\"
		}," + "  {
		\"lon\": 0.002, \"lat\": 0.001, \"desc\": \"test5\"
		}," + "  {
		\"lon\": 0.001, \"lat\": 0.001, \"desc\": \"test2\"
		}]";
		
    Gson gson = new Gson();
		
    Location [] al = gson.fromJson (jsonString, Location[].class);
		
    List < Location > tl = Arrays.asList(al);
		
    Collections.sort(tl);
		
    List < Location > fl = new ArrayList < Location > ();
		
    Iterator < Location > itr = tl.iterator();
		
    Location current = itr.next();
		
    while (itr.hasNext())  {
		
        Location l = itr.next();
			
        if (l.equals(current))  {
			
            current.desc += "," + l.desc;
				
            itr.remove();
				
        
			} else  {
			
            fl.add(current);
				
            current = l;
				
        
			}
    
		}
    System.out.println (gson.toJson(fl));
		

	}


}