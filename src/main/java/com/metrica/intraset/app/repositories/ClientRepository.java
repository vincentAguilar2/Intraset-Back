package com.metrica.intraset.app.repositories;

@org.springframework.stereotype.Repository
public interface ClientRepository extends
		org.springframework.data.jpa.repository.JpaRepository<com.metrica.intraset.app.model.Client, java.util.UUID> {

}
