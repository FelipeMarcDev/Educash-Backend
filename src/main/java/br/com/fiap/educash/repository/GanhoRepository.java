package br.com.fiap.educash.repository;


import br.com.fiap.educash.model.Ganho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface GanhoRepository extends JpaRepository<Ganho, Long> {
}