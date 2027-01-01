package com.crickbridge.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.Tournament;
import com.crickbridge.entities.TournamentFormat;
import com.crickbridge.entities.TournamentStatus;

public interface TournamentRepo extends JpaRepository<Tournament, Long> {

	List<Tournament> findByOrganizer_Id(Long userId);

	List<Tournament> findByStatus(TournamentStatus status);

	List<Tournament> findByFormat(TournamentFormat format);

	List<Tournament> findByStatusAndStartDateAfter(TournamentStatus status, LocalDate date);
}
