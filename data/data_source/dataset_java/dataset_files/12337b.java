public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String cost = text.toString().trim();
		
    if (! cost.endsWith(".") && cost.contains("."))  {
		
        cost = String.format("%.2f", Double.parseDouble(cost));
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(cost);
		
    costEditText.setSelection(cost.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}