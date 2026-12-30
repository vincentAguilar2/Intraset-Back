package com.metrica.intraset.app.repositories;

@org.springframework.stereotype.Repository
public interface ProjectRepository extends
		org.springframework.data.jpa.repository.JpaRepository<com.metrica.intraset.app.model.Project, java.util.UUID> {

}
