package dev.yaidercc.ligapro.Repository;

import dev.yaidercc.ligapro.Model.Team;

import java.util.List;

public interface ITeamRepository {
    Team findById(Long id);
    List<Team> findAll();
}
