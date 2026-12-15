package test.core.lambdaInAnonymous;

public class Employee {
	private Long id;
	private String empName;
	private String dept;
	private Long salary;
	
	
	public Employee(Long id, String empName, String dept, Long salary) {
		super();
		this.id = id;
		this.empName = empName;
		this.dept = dept;
		this.salary = salary;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public Long getSalary() {
		return salary;
	}
	public void setSalary(Long salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", empName=" + empName + ", dept=" + dept + ", salary=" + salary + "]";
	}
	
	
}
