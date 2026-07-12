public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    String firstName = getTextField(firstNameTextField);
		
    String lastName = getTextField(lastNameTextField);
		
    String emailAddress = getTextField(emailTextField);
		
    if (isValidInput(firstName, lastName, emailAddress))  {
		
        personArrayList.add (new Person(firstName, lastName, emailAddress));
			
        System.out.println ("Person added!");
			
    
		}

	}


}