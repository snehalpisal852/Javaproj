package indirect_reln;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PersonBean p=new PersonBean();
		p.setPid(123);
		p.setPname("Rohit");
		
		System.out.println("Person ID:- "+p.getPid());
		System.out.println("Person Name:- "+p.getPname());
		
		System.out.println("\n---Prof Bean -----");
		
		ProfBean pr =new ProfBean();
		pr.setProfid(1034);
		pr.setProfname("Alok");
		pr.setPb(p);
		
		System.out.println("Prof ID:- "+pr.getProfid());
		System.out.println("Prof Name:- "+pr.getProfname());
		System.out.println(pr.getPb());
		
		
		
		
		
	}

}
