public class GPTCloneBench  {

 private XSSFFont transform (XSSFWorkbook workbookNew, HSSFFont fontOld)  {
	
    XSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setFontName(fontOld.getFontName());
		
    fontNew.setFontHeight((short) fontOld.getFontHeight());
		
    fontNew.setBoldweight(fontOld.getBoldweight());
		
    fontNew.setItalic(fontOld.getItalic());
		
    fontNew.setTypeOffset(fontOld.getTypeOffset());
		
    fontNew.setUnderline(fontOld.getUnderline());
		
    fontNew.setCharSet(fontOld.getCharSet());
		
    fontNew.setSubscript(fontNew.getTypeOffset()==Font.SS_SUB);
		
    fontNew.setColor(fontOld.getColor());
		
    fontNew.setStrikeout(fontOld.getStrikeout());
		
    return fontNew;
		

	}


}