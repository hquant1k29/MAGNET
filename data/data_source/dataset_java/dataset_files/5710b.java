public class GPTCloneBench  {

public synchronized void afterTextChanged(final Editable text)  {
	
    String cost = text.toString().trim();
		
    if (!cost.endsWith(".") && cost.contains("."))  {
		
        int indexOf = cost.indexOf(".");
			
        if(cost.length() > indexOf + 3)  {
			
            String beforeDecimal = cost.substring(0, indexOf);
				
            String afterDecimal = cost.substring(indexOf + 1, indexOf + 3);
				
            cost = beforeDecimal + "." + afterDecimal;
				
        
			}
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(cost);
		
    costEditText.setSelection(costEditText.getText().toString().trim().length());
		
    costEditText.addTextChangedListener(this);
		

	}


}