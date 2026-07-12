public class GPTCloneBench  {

 public synchronized void afterTextChanged (final Editable text)  {
	
    String cost = text.toString().trim();
		
    int numDecimalSpaces = 0;
		
    if(cost.contains("."))  {
		
        numDecimalSpaces = cost.split("\\.")[1].length();
			
    
		}
    if (!cost.endsWith(".") && numDecimalSpaces > 2)  {
		
        String numberBeforeDecimal = cost.split("\\.")[0];
			
        String numberAfterDecimal = cost.split("\\.")[1].substring(0, 2);
			
        cost = numberBeforeDecimal + "." + numberAfterDecimal;
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(cost);
		
    costEditText.setSelection(costEditText.getText().toString().trim().length());
		
    costEditText.addTextChangedListener(this);
		

	}


}