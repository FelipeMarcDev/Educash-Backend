package br.com.fiap.educash.repository;


import br.com.fiap.educash.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface GastoRepository extends JpaRepository<Gasto, Long> {
}