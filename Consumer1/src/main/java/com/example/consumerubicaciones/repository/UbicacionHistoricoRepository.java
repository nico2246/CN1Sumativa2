package com.example.consumerubicaciones.repository;

import com.example.consumerubicaciones.entity.UbicacionHistorico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UbicacionHistoricoRepository extends JpaRepository<UbicacionHistorico, Long> {

    <S extends UbicacionHistorico> S save(S u);}
