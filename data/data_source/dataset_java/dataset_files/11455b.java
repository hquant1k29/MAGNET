public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    String firstName = firstNameTextField.getText ().trim();
		
    String lastName = lastNameTextField.getText ().trim();
		
    String emailAddress = emailTextField.getText ().trim();
		
    if (!hasEmptyFields(firstName, lastName, emailAddress) && Email.isValid(emailAddress))  {
		
        storePersonDetails(firstName, lastName, emailAddress);
			
    
		}

	}


}