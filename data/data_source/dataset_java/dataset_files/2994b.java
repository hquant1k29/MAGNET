public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Test t = new Test ();
		
    String [] allQueryStrings = new String []  {
		"INSERT INTO `TABLENAME` VALUES(true, false, 2.5);
			", "INSERT INTO `TABLENAME` VALUES(45, 25, 'x'),(14.7, true, false);
			",
    "INSERT INTO `TABLENAME` VALUES('a', 4.3, 5.6),('z',10, 12.2);
			", "INSERT INTO `TABLENAME` VALUES(true, 'y', 1.6),(false, 15, 6.7);
			" 
		};
    for (String queryString : allQueryStrings)  {
		
        System.out.println (queryString);
			
        for (String values : t.extractValues (queryString))  {
			
            System.out.println (values);
				
        
			}
    
		}

	}


}