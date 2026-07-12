public class GPTCloneBench  {

public synchronized void afterTextChanged (final Editable text)  {
	
    javax.swing.text.NumberFormatter nf = new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#.##"));
		
    String costString = text.toString().trim();
		
    if(!costString.endsWith(".") && costString.contains("."))  {
		
        costString = nf.valueToString(Double.parseDouble(costString));
			
    
		}
    costEditText.removeTextChangedListener(this);
		
    costEditText.setText(costString);
		
    costEditText.setSelection(costString.length());
		
    costEditText.addTextChangedListener(this);
		

	}


}