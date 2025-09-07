package SukrutCo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import SukrutCo.Entity.AspirantEntity;
import SukrutCo.Repo.AspirantRepo;

@Service
public class ServiceImpl implements AspService {

	@Autowired
	private AspirantRepo repo;

	@Override
	public List<AspirantEntity> fetchAll() {

		return repo.findAll();

	}

	@Override
	public AspirantEntity getById(int Aid) {

		return repo.getById(Aid);

	}

	@Override
	public String saveRecords(AspirantEntity asp) {

		AspirantEntity saved = repo.save(asp);
		

		if(saved!=null) {
			
			return "record saved ";
		}else {
			return "plz check once";
		}
	
	}

}
