public class GPTCloneBench  {

public synchronized void afterTextChanged(final Editable text)  {
	
    String cost = text.toString().trim();
		
    if (!cost.endsWith(".") && cost.contains("."))  {
		
        int indexOf = cost.indexOf(".");
			
        if(cost.length() > indexOf + 3)  {
			
            String[] parts = cost.split("\\.");
				
            String numberBeforeDecimal = parts[0];
				
            String numberAfterDecimal = parts[1];
				
            numberAfterDecimal = numberAfterDecimal.substring(0, 2);
				
            cost = numberBeforeDecimal + "." + numberAfterDecimal;
				
        
			}
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(cost);
		
    costEditText.setSelection(costEditText.getText().toString().trim().length());
		
    costEditText.addTextChangedListener(this);
		

	}


}