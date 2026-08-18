package dev.yaidercc.ligapro.Repository;

import dev.yaidercc.ligapro.Model.Team;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Repository
public class TeamRepositoryJson implements ITeamRepository {

    private List<Team> teams;

    public TeamRepositoryJson (){
        getTeamsFromFile();
    }

    private void getTeamsFromFile() {
        Resource resource = new ClassPathResource("teams.json");
        ObjectMapper mapper = new ObjectMapper();
        try {
            teams = Arrays.asList(mapper.readValue(resource.getFile(),Team[].class));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Team findById(Long id) {
        return teams.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Team> findAll() {
        return teams;
    }
}
