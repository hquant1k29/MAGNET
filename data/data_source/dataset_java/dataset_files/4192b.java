public class GPTCloneBench  {

public void addView (View v)  {
	
    EditText firstInput = findViewById (R.id.first);
		
    EditText secondInput = findViewById (R.id.second);
		
    TextView output = findViewById (R.id.result);
		
    double outputValue;
		
    if (TextUtils.isEmpty (firstInput.getText ().toString ()))  {
		
        firstInput.setError ("This field can't be empty");
			
    
		} else if (TextUtils.isEmpty (secondInput.getText ().toString ()))  {
		
        secondInput.setError ("This field can't be empty");
			
    
		} else  {
		
        double secondInputValue = Double.parseDouble (secondInput.getText ().toString ());
			
        double firstInputValue = Double.parseDouble (firstInput.getText ().toString ());
			
        outputValue = firstInputValue + secondInputValue;
			
        output.setText ("" + outputValue);
			
    
		}

	}


}