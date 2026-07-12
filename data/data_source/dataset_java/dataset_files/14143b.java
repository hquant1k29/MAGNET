public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = XSSFFont.defaultFont();
		
    fontNew.setAttributes(fontOld.getAttributes());
		
    return fontNew;
		

	}


}