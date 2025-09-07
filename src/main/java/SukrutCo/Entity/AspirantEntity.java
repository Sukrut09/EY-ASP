package SukrutCo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AspirantEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer Aid;

	private String Aname;

	public Integer getAid() {
		return Aid;
	}

	public void setAid(Integer aid) {
		Aid = aid;
	}

	public String getAname() {
		return Aname;
	}

	public void setAname(String aname) {
		Aname = aname;
	}

	@Override
	public String toString() {
		return "AspirantEntity [Aid=" + Aid + ", Aname=" + Aname + ", getAid()=" + getAid() + ", getAname()="
				+ getAname() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}

	public AspirantEntity() {
		// TODO Auto-generated constructor stub
	}

}
