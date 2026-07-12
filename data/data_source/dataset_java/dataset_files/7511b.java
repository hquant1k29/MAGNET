public class GPTCloneBench  {

 public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
	
    File dstFile = new File(strAbsPathDest + file.getFileName().toString().substring(strAbsPathSrc.length()));
		
    if(dstFile.exists()) return FileVisitResult.CONTINUE;
		
    if (!dstFile.getParentFile().exists()) dstFile.getParentFile().mkdirs();
		
    CopyOption[] options = new CopyOption[] {
		
        StandardCopyOption.ATOMIC_MOVE
    
		};
    Files.copy(file, dstFile.toPath(), options);
		
    return FileVisitResult.CONTINUE;
		

	}


}