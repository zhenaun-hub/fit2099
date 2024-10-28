package game.items.trades;

import edu.monash.fit2099.engine.actors.Actor;

public interface Trade {
    void execute(Actor actor);

    String getRewardName();
}
