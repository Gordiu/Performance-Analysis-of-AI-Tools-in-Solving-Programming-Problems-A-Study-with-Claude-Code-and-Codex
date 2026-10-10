/**
 * 495. Teemo Attacking
 *
 * Object-oriented solution: the poison effect is modeled as an object that
 * keeps track of when it expires and how long the target has been poisoned.
 */
class Solution {

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        PoisonEffect poison = new PoisonEffect(duration);
        Teemo teemo = new Teemo(poison);

        for (int second : timeSeries) {
            teemo.attackAt(second);
        }

        return poison.getTotalPoisonedSeconds();
    }
}

/** The attacker: every attack applies (or refreshes) the poison effect. */
class Teemo {

    private final PoisonEffect poison;

    Teemo(PoisonEffect poison) {
        this.poison = poison;
    }

    void attackAt(int second) {
        poison.applyAt(second);
    }
}

/** The poison on the target, with a timer that is reset on every new attack. */
class PoisonEffect {

    private final int duration;
    private int expiresAt;
    private int totalPoisonedSeconds;

    PoisonEffect(int duration) {
        this.duration = duration;
        this.expiresAt = 0;
        this.totalPoisonedSeconds = 0;
    }

    /**
     * Applies the poison at the given second. Only the seconds that were not
     * already covered by the previous application are added to the total.
     */
    void applyAt(int second) {
        int newExpiration = second + duration;
        int start = Math.max(second, expiresAt);

        totalPoisonedSeconds += newExpiration - start;
        expiresAt = newExpiration;
    }

    int getTotalPoisonedSeconds() {
        return totalPoisonedSeconds;
    }
}
