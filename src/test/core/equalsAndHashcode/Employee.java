package test.core.equalsAndHashcode;

public class Employee{
	int id;
	String name;
	Employee(){};
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public int hashCode() {
		System.out.println("hash code called");
		final int prime = 31;
		int result = 1;
		result = prime * result + id;
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		return result;
		
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		if (id != other.id)
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		return true;
	}
	
	
/*	@Override
		public boolean equals(Object obj) {
			// TODO Auto-generated method stub
			return true;
		}
	
	@Override
	public int hashCode() {
		System.out.println("--- hashcode() called");
		return 34276549;
	}*/

}
