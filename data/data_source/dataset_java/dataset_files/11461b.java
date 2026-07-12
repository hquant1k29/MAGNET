public class GPTCloneBench  {

 public synchronized void afterTextChanged (final Editable text)  {
	
    String cost = text.toString ().trim ();
		
    if (! cost.endsWith (".") && cost.contains ("."))  {
		
        String[] costArray = cost.split ("\\.");
			
        String numberBeforeDecimal = costArray [0];
			
        double numberAfterDecimal = Double.parseDouble ("0." + costArray [1]);
			
        if (numberAfterDecimal > 0.99) {
			
            numberAfterDecimal = 0.99;
				
        
			}
        DecimalFormat df = new DecimalFormat("#.00");
			
        cost = numberBeforeDecimal + "." + df.format(numberAfterDecimal).split ("\\.")[1];
			
    
		}
    costEditText.removeTextChangedListener (this);
		
    costEditText.setText (cost);
		
    costEditText.setSelection (costEditText.getText ().toString ().trim ().length ());
		
    costEditText.addTextChangedListener (this);
		

	}


}