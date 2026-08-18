package dev.yaidercc.ligapro.Config;

import dev.yaidercc.ligapro.Model.Team;
import dev.yaidercc.ligapro.Repository.ITeamRepository;
import dev.yaidercc.ligapro.Service.TeamService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Comparator;
import java.util.List;

@Configuration
public class TeamConfig {

    @Bean
    public TeamService teamsServiceSorted(ITeamRepository repository){
        return new TeamService(repository){
            @Override
            public List<Team> findAll(){
                List<Team> teams = super.findAll();
                teams.sort(Comparator.comparing(Team::getName));
                return teams;
            }
        };
    }
}
