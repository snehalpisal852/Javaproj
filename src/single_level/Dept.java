package single_level;

public class Dept extends college {
	
	//extends is keyword used to share details of parent class
	//with the child class 
	
	private int deptid;
	private String deptname;
	public int getDeptid() {
		return deptid;
	}
	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}
	public String getDeptname() {
		return deptname;
	}
	public void setDeptname(String deptname) {
		this.deptname = deptname;
	}
	public void setStudname(String string) {
		// TODO Auto-generated method stub
		
	}
	public void setStudid(int i) {
		// TODO Auto-generated method stub
		
	}
	public int getStudid() {
		int studid = 0;
		// TODO Auto-generated method stub
		return studid;
	}
	
	
	
	

}
