public class GPTCloneBench  {

 private Font transform(HSSFFont fontOld)  {
	
    Font fontNew = Font.defaultFont();
		
    fontNew.setAttributes(fontOld.getAttributes());
		
    return fontNew;
		

	}


}