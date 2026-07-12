public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    String firstName = retrieveText(firstNameTextField);
		
    String lastName = retrieveText(lastNameTextField);
		
    String emailAddress = retrieveText(emailTextField);
		
    if (validatePersonDetails(firstName, lastName, emailAddress))  {
		
        addToArrayList(new Person(firstName, lastName, emailAddress));
			
        System.out.println ("Person added!");
			
    
		}

	}


}