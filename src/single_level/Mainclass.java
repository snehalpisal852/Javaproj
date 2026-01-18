package single_level;

public class Mainclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Dept d=new Dept();
		d.setCid(1234);
		d.setCname("ARMIET");
		d.setDeptid(10233);
		d.setDeptname("Comps");
		
		
		System.out.println("College ID:- "+ d.getCid());
		System.out.println("College Name:- "+d.getCname());
		System.out.println("Dept ID:- "+d.getDeptid());
		System.out.println("Dept Name:- "+d.getDeptname());
		
		
		
		
		Studentclass s =new Studentclass();
		s.setCid(1234);
		s.setCname("ARMIET");
		s.setStudid(10233);
		s.setStudname("Snehal");
		
		System.out.println("______________");
		System.out.println("College ID:- "+ s.getCid());
		System.out.println("College Name:- "+s.getCname());
		System.out.println("Stud Name:- "+ s.getStudname());
		System.out.println("Stud ID:-" + s.getStudid());
		
		
	}

}
