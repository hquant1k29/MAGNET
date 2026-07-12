public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    String total = text.toString().trim();
		
    if (! total.endsWith(".") && total.contains("."))  {
		
        total = new BigDecimal(total).setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(total);
		
    costEditText.setSelection(total.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}