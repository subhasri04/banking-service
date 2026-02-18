package in.gopal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.gopal.model.Address;
import in.gopal.model.User;

public interface AddressRepository extends JpaRepository<Address, Integer> {
	
	List<Address> findByUser(User user);

}
