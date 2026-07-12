public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    String firstName = firstNameTextField.getText ();
		
    String lastName = lastNameTextField.getText ();
		
    String emailAddress = emailTextField.getText ();
		
    if (!firstName.isEmpty() && !lastName.isEmpty() && Email.isValid(emailAddress))  {
		
        addPersonToDatabase(firstName, lastName, emailAddress);
			
    
		}

	}


}