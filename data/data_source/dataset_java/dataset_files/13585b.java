public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = this.workbookNew.createFont();
		
    fontNew.setAttributes(fontOld.getAttributes());
		
    return fontNew;
		

	}


}