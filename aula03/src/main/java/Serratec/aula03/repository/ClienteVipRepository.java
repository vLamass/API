package Serratec.aula03.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import Serratec.aula03.classes.ClienteVip;


public interface ClienteVipRepository extends JpaRepository<ClienteVip, Long> {
}
