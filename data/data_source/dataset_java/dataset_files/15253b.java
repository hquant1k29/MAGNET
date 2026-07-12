public class GPTCloneBench  {

 private void transform (Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    alterStyle(styleNew, styleOld);
		
    mapHashWithStyle(hash, styleNew);
		

	}


}