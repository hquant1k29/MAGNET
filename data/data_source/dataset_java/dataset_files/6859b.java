public class GPTCloneBench  {

 private XSSFFont transform (XSSFWorkbook workbookNew, HSSFFont fontOld)  {
	
    XSSFFont fontNew = workbookNew.createFont();
		
    fontNew.setFontName(fontOld.getFontName());
		
    fontNew.setFontHeightInPoints((short) fontOld.getFontHeight());
		
    fontNew.setBold(fontOld.getBoldweight() == Font.BOLD);
		
    fontNew.setItalic(fontOld.getItalic());
		
    fontNew.setTypeOffset(fontOld.getTypeOffset());
		
    fontNew.setSuperScript(fontNew.getTypeOffset()==Font.SS_SUB);
		
    fontNew.setUnderline(fontOld.getUnderline());
		
    fontNew.setCharSet(fontOld.getCharSet());
		
    fontNew.setColor((short) fontOld.getColor());
		
    fontNew.setStrikeout(fontOld.getStrikeout());
		
    return fontNew;
		

	}


}