public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String price = text.toString().trim();
		
    if (! price.endsWith(".") && price.contains("."))  {
		
        DecimalFormat twoDForm = new DecimalFormat("#.##");
			
        price = twoDForm.format(Double.valueOf(price));
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(price);
		
    costEditText.setSelection(price.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}