public class GPTCloneBench  {

private void addPersonButtonActionPerformed (java.awt.event.ActionEvent evt)  {
	
    String firstName = getAndValidateText(firstNameTextField, "First Name is missing");
		
    String lastName = getAndValidateText(lastNameTextField, "Last Name is missing");
		
    String emailAddress = getAndValidateText(emailTextField, "E-Mail address is missing");
		
    if (!firstName.isEmpty() && !lastName.isEmpty() && Email.isValid(emailAddress))  {
		
        personArrayList.add(new Person(firstName, lastName, emailAddress));
			
        System.out.println("Person added!");
			
    
		}

	}


}