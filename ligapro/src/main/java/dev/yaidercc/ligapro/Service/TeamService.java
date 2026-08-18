package dev.yaidercc.ligapro.Service;

import dev.yaidercc.ligapro.Model.Team;
import dev.yaidercc.ligapro.Repository.ITeamRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Primary
@Service
public class TeamService {

    @Value("${config.maximun-participants}")
    private Long maximunParticipants;

    private final ITeamRepository repository;

    public TeamService(ITeamRepository repository) {
        this.repository = repository;
    }

    public Team findById(Long id) {
        return repository.findById(id);
    }

    public List<Team> findAll() {
        return repository.findAll();
    }


}
