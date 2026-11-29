package com.fitmetrics.api.repository;

import com.fitmetrics.api.model.MedicionHistoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicionRepository extends JpaRepository<MedicionHistoria, Integer> {

    List<MedicionHistoria> findByUsuarioIdUsuarioOrderByFechaMedicionDesc(Integer idUsuario);
}
