public class GPTCloneBench  {

  private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    String firstName = firstNameTextField.getText ();
		
    String lastName = lastNameTextField.getText ();
		
    String emailAddress = emailTextField.getText ();
		
    
    if (firstName.equals("") || lastName.equals("") || emailAddress.equals(""))  {
		
        System.out.println("One or more fields are missing");
			
        return;
			
    
		}
    
    if (!Email.isValid(emailAddress))  {
		
        System.out.println("E-Mail address is invalid");
			
        return;
			
    
		}
    
    personArrayList.add(new Person(firstName, lastName, emailAddress));
		
    System.out.println("Person added!");
		
	

	}


}