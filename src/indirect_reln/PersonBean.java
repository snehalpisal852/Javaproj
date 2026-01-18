package indirect_reln;

public class PersonBean {
	
	//Indirect relationship
	//AGGREGATION RELATIONSHIP
	//Wrapper class
	//Bean with other bean 
	//HAS-A Relationship
	
	private int pid;
	private String pname;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	
	@Override
	public String toString() {
		return "PersonBean [pid=" + pid + ", pname=" + pname + "]";
	}
	
	
	//toString 
	
	
	
	

}
