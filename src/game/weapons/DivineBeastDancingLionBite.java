package game.weapons;

public class DivineBeastDancingLionBite extends EffectIntrinsicWeapon{

    private static final int BITE_DAMAGE = 150;
    private static final String BITE_VERB = " bites ";
    private static final int BITE_HIT_RATE = 30;

    public DivineBeastDancingLionBite() {
        super(BITE_DAMAGE, BITE_VERB, BITE_HIT_RATE);
    }
}
