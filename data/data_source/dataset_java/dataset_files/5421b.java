public class GPTCloneBench  {

private HSSFFont transform (HSSFWorkbook workbookNew, XSSFFont fontOld)  {
	
    HSSFFont fontNew = workbookNew.createFont ();
		
    fontNew.setFontName(fontOld.getFontName());
		
    fontNew.setColor(fontOld.getColor());
		
    fontNew.setFontHeight(fontOld.getFontHeight());
		
    fontNew.setBoldweight(fontOld.getBoldweight());
		
    fontNew.setUnderline(fontOld.getUnderline());
		
    fontNew.setItalic(fontOld.getItalic());
		
    fontNew.setStrikeout(fontOld.getStrikeout());
		
    fontNew.setCharSet(fontOld.getCharSet());
		
    fontNew.setTypeOffset(fontOld.getTypeOffset());
		
    return fontNew;
		

	}


}