public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = new XSSFFont();
		
    fontNew = this.workbookNew.createFont();
		
    fontNew = (XSSFFont) fontOld.clone();
		
    return fontNew;
		

	}


}