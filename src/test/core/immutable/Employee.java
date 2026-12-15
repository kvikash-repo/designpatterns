package test.core.immutable;

final public class Employee {
	final private int id;
	final private String ename;
	final private Address address;
	
	public Employee(int id, String ename,Address address) {
		this.id = id;
		this.ename = ename;
		this.address = address;
	}
	
	public int getId() {
		return id;
	}
	public String getEname() {
		return ename;
	}
	
	public Address getAddress() {
		//return address;
		//return new Address(address.getCity(), address.getState(), address.getCountry());
		//  return new Address(address);// to use copy constructor send same object
		return Address.getInstance(address);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", ename=" + ename + ", address=" + address + "]";
	}

	
	
	
}
