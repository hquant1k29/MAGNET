public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String amount = text.toString().trim();
		
    if (! amount.endsWith(".") && amount.contains("."))  {
		
        DecimalFormat df = new DecimalFormat("#.##");
			
        df.setRoundingMode(RoundingMode.DOWN);
			
        amount = df.format(Double.parseDouble(amount));
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(amount);
		
    costEditText.setSelection(amount.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}