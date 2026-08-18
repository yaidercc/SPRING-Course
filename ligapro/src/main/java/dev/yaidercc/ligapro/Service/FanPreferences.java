package dev.yaidercc.ligapro.Service;

import dev.yaidercc.ligapro.Model.Team;
import dev.yaidercc.ligapro.Repository.ITeamRepository;
import dev.yaidercc.ligapro.Repository.TeamRepositoryMemory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@SessionScope
@Component
public class FanPreferences {
    private final ITeamRepository repository;
    private Team fanFavoriteTeam;

    public FanPreferences(ITeamRepository repository) {
        this.repository = repository;
    }

    public Team getFanFavoriteTeam() {
        return fanFavoriteTeam;
    }

    public void setFanFavoriteTeam(String fanFavoriteTeam) {
        this.fanFavoriteTeam = repository.findAll().stream().filter(t -> t.getName().toLowerCase().equals(fanFavoriteTeam.toLowerCase())).findFirst().orElse(null);
    }
}
