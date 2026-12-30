package Set;

import java.util.Objects;

public class Student {

	public String name;
	public int rollNo;
	
	public Student(String name , int rollNo)
	{
		this.name = name;
		this.rollNo = rollNo;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNo=" + rollNo + "]";
	}

	
	///This provides uniqeness to every object in the hashset using one variable
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(rollNo));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return rollNo == other.rollNo;
	}
	
	
}
