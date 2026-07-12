public class GPTCloneBench  {

private void addPersonButtonActionPerformed(java.awt.event.ActionEvent evt)  {
	
    String firstName = firstNameTextField.getText();
		
    if (firstName.equals(""))  {
		
        System.out.println("First Name is missing");
			
        return;
			
    
		}
    String lastName = lastNameTextField.getText();
		
    if (lastName.equals(""))  {
		
        System.out.println("Last Name is missing");
			
        return;
			
    
		}
    String emailAddress = emailTextField.getText();
		
    if (emailAddress.equals(""))  {
		
        System.out.println("E-Mail address is missing");
			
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