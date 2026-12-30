package com.metrica.intraset.credentials.repositories;

@org.springframework.stereotype.Repository
public interface UserCredentialsRepository extends
		org.springframework.data.jpa.repository.JpaRepository
		<com.metrica.intraset.credentials.model.UserCredentials, java.util.UUID> {

}
