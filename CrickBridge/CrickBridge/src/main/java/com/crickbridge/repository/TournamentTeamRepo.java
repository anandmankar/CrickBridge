
package com.crickbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickbridge.entities.CompositeTournamentTeam;
import com.crickbridge.entities.RegistrationStatus;
import com.crickbridge.entities.TournamentTeam;

public interface TournamentTeamRepo extends JpaRepository<TournamentTeam, CompositeTournamentTeam> {

    List<TournamentTeam> findByTournament_TournamentId(Long id);

    List<TournamentTeam> findByTeam_Id(Long id);

    boolean existsByTournament_TournamentIdAndTeam_IdAndStatus(
            Long tournamentId,
            Long teamId,
            RegistrationStatus status
    );
}
