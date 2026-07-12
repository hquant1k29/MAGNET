public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String cost = text.toString().trim();
		
    if (! cost.endsWith(".") && cost.contains("."))  {
		
        cost = new java.math.BigDecimal(cost).setScale(2, java.math.RoundingMode.HALF_UP).toString();
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(cost);
		
    costEditText.setSelection(cost.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}