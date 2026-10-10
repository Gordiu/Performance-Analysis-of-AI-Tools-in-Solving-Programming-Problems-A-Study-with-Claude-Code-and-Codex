class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        PoisonEffect poison = new PoisonEffect(duration);
        Enemy ashe = new Enemy();
        Hero teemo = new Hero(poison);

        for (int second : timeSeries) {
            teemo.attack(ashe, second);
        }

        return ashe.getTotalPoisonedSeconds();
    }
}

/** The poison applied by an attack, lasting a fixed number of seconds. */
class PoisonEffect {
    private final int duration;

    PoisonEffect(int duration) {
        this.duration = duration;
    }

    /** First second at which a poison applied at {@code second} is no longer active. */
    int endsAt(int second) {
        return second + duration;
    }
}

/** The attacker, who poisons an enemy with every attack. */
class Hero {
    private final PoisonEffect poison;

    Hero(PoisonEffect poison) {
        this.poison = poison;
    }

    void attack(Enemy target, int second) {
        target.receivePoison(second, poison);
    }
}

/** The target, which keeps track of how long it has been poisoned. */
class Enemy {
    private int totalPoisonedSeconds;
    private int poisonedUntil;

    /**
     * Applies the poison at the given second. If a previous poison is still
     * active its timer is reset, so only the newly covered seconds are counted.
     */
    void receivePoison(int second, PoisonEffect poison) {
        int newEnd = poison.endsAt(second);
        int start = Math.max(second, poisonedUntil);

        if (newEnd > start) {
            totalPoisonedSeconds += newEnd - start;
            poisonedUntil = newEnd;
        }
    }

    int getTotalPoisonedSeconds() {
        return totalPoisonedSeconds;
    }
}
