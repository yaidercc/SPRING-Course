package dev.yaidercc.ligapro.Repository;

import dev.yaidercc.ligapro.Model.Team;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Primary
@Repository
public class TeamRepositoryMemory implements ITeamRepository{

    List<Team> teams = new ArrayList<>(Arrays.asList(
            new Team(1L, "Atlético Nacional", "Medellín", 1947, 44000),
            new Team(2L, "Deportivo Independiente Medellín", "Medellín", 1913, 44000),
            new Team(3L, "Millonarios FC", "Bogotá", 1946, 36343),
            new Team(4L, "América de Cali", "Cali", 1927, 45893),
            new Team(5L, "Deportivo Cali", "Cali", 1912, 45893),
            new Team(6L, "Junior FC", "Barranquilla", 1924, 46692),
            new Team(7L, "Once Caldas", "Manizales", 1953, 28000),
            new Team(8L, "Deportes Tolima", "Ibagué", 1954, 28000),
            new Team(9L, "Independiente Santa Fe", "Bogotá", 1941, 36343),
            new Team(10L, "Atlético Bucaramanga", "Bucaramanga", 1972, 28000)
    ));

    @Override
    public Team findById(Long id) {
        return teams.stream().filter(t-> t.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Team> findAll() {
        return teams;
    }
}
