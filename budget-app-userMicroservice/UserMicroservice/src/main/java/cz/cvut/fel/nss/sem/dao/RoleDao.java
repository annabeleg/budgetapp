package cz.cvut.fel.nss.sem.dao;


import cz.cvut.fel.nss.sem.model.Role;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleDao extends CrudRepository<Role, Long>{

    Role findRoleByName(String name);
}
