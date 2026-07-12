public class GPTCloneBench  {

 public static void closeAll (ResultSet rs, Statement st, Connection cn)  {
	
    try  {
		
        if(rs != null) rs.close ();
			
        if(st != null) st.close ();
			
        if(cn != null) cn.close ();
			
    
		} catch (SQLException se)  {
		     
    
		}

	}


}