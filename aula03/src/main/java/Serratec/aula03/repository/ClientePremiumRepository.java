package Serratec.aula03.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Serratec.aula03.classes.ClientePremium;

public interface ClientePremiumRepository extends JpaRepository<ClientePremium, Long> {
}
