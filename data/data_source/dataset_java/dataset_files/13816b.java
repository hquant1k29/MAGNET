public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    if (checkUserInput())  {
		
        personArrayList.add(new Person(firstNameTextField.getText (), lastNameTextField.getText (), emailTextField.getText ()));
			
        System.out.println ("Person added!");
			
    
		}

	}


}