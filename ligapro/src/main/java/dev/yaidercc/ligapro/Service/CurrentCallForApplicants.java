package dev.yaidercc.ligapro.Service;

import dev.yaidercc.ligapro.Model.PlayerRecord;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.ArrayList;
import java.util.List;

@RequestScope
@Component
public class CurrentCallForApplicants {
    private List<PlayerRecord> players = new ArrayList<>();;

    public void addNewPlayer(String name,int dorsal){
        players.add(new PlayerRecord(name,dorsal));
    }

    public List<PlayerRecord> getPlayers() {
        return players;
    }
}
