package com.main.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.main.model.Project;
import com.main.model.User;

@Repository
public interface Projectrepo extends JpaRepository<Project,Long>{
//
//	List<Project> findByOwner(User user);
	
	List<Project> findByNameContainingAndTeamContaining(String partialName, User user);

//	@Query("select p from Project p join p.team t where t=user")
//	List<Project> findProjectByTeam(@Param("user") User user);
	
	List<Project> findByTeamContainingOrOwner(User user, User owner);

}
