public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    Person person = new Person(firstNameTextField.getText (), lastNameTextField.getText (), emailTextField.getText ());
		
    if (validateAndStorePersonDetails(person))  {
		
        System.out.println ("Person added!");
			
    
		}

	}


}