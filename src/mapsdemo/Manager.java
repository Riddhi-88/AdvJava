package mapsdemo;

import java.util.Objects;

/**
* Author :Riddhi.Shukla
* Date  :Sep 9, 2025
* Time    :3:29:03 PM
* project :CoreJava
*/

public class Manager {

private int id;
    private String name;
    
    
    
    public Manager(int id, String name) {
		this.id = id;
		this.name = name;
	}



	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}


//override equal and hash code so hashmap can identify manager easily
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Manager other = (Manager) obj;
		return id == other.id && Objects.equals(name, other.name);
	}



	public void display() {
        System.out.printf("👨‍💼 Manager ID: %d | Name: %s%n", id, name);
    }

}
