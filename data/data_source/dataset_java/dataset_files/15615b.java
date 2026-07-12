public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    try  {
		
        personArrayList.add(makePerson());
			
        System.out.println("Person added!");
			
    
		} catch (InvalidEmailException e)  {
		
        System.out.println("E-Mail address is invalid: " + e.getMessage());
			
    
		} catch (MissingInformationException e)  {
		
        System.out.println("Missing information: " + e.getMessage());
			
    
		}

	}


}