public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    translateStyle(styleNew, styleOld);
		
    styleMap.set(hash, styleNew);
		

	}


}