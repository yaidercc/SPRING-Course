package dev.yaidercc.ligapro.Controller;

import dev.yaidercc.ligapro.Model.PlayerRecord;
import dev.yaidercc.ligapro.Model.Team;
import dev.yaidercc.ligapro.Service.CurrentCallForApplicants;
import dev.yaidercc.ligapro.Service.FanPreferences;
import dev.yaidercc.ligapro.Service.TeamService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamService teamService;
    private final TeamService teamServiceSorted;
    private final CurrentCallForApplicants currentCallForApplicants;
    private final FanPreferences fanPreferences;

    public TeamController(
            TeamService teamService,
            @Qualifier("teamsServiceSorted") TeamService teamServiceSorted,
            CurrentCallForApplicants currentCallForApplicants,
            FanPreferences fanPreferences
            ) {
        this.teamService = teamService;
        this.teamServiceSorted = teamServiceSorted;
        this.currentCallForApplicants = currentCallForApplicants;
        this.fanPreferences = fanPreferences;
    }

    @GetMapping()
    public List<Team> findAll() {
        return teamService.findAll();
    }
    @GetMapping("sorted")
    public List<Team> findAllTeamsSorted() {
        return teamServiceSorted.findAll();
    }

    @GetMapping("/{id}")
    public Team findById(@PathVariable Long id) {
        return teamService.findById(id);
    }

    @GetMapping("applicants")
    public List<PlayerRecord> callForApplicants() {
        return currentCallForApplicants.getPlayers();
    }

    @GetMapping("fan-preferences")
    public Team fanPreferences() {
        return fanPreferences.getFanFavoriteTeam();
    }

    @PostMapping("applicants")
    public PlayerRecord addPlayerToCallApplicants(@RequestBody PlayerRecord playerRecord){
        currentCallForApplicants.addNewPlayer(playerRecord.name(),playerRecord.dorsal());
        return playerRecord;
    }

    @PostMapping("fan-preferences")
    public Team setFanPreferences(@RequestParam String favoriteTeam) {
        fanPreferences.setFanFavoriteTeam(favoriteTeam);
        return fanPreferences.getFanFavoriteTeam();
    }

}
