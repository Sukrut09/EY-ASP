package SukrutCo.Service;

import java.util.List;

import SukrutCo.Entity.AspirantEntity;

public interface AspService {
	
	public List<AspirantEntity> fetchAll();
	
	public AspirantEntity getById(int Aid);
	
	public String saveRecords(AspirantEntity asp);

}
