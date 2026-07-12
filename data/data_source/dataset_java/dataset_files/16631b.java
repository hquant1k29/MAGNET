public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    Person person = createPersonFromFields();
		
    if (person == null)  {
		
        System.out.println("One or more fields are empty or invalid");
			
    
		} else  {
		
        personArrayList.add(person);
			
        System.out.println("Person added!");
			
    
		}

	}


}