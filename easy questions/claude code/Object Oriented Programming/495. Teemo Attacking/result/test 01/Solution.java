/**
 * 495. Teemo Attacking
 *
 * Object-oriented solution: the poison effect is modeled as an object that
 * keeps track of its own state (when it ends and how long it has been active),
 * while the hero is responsible for applying attacks to the target.
 */
class Solution {

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        Champion ashe = new Champion();
        Attacker teemo = new Attacker(duration);

        for (int second : timeSeries) {
            teemo.attack(ashe, second);
        }

        return ashe.getTotalPoisonedSeconds();
    }
}

/** The hero that applies poison attacks with a fixed duration. */
class Attacker {

    private final int poisonDuration;

    Attacker(int poisonDuration) {
        this.poisonDuration = poisonDuration;
    }

    void attack(Champion target, int second) {
        target.receivePoison(second, poisonDuration);
    }
}

/** The champion being attacked, which owns its poison status. */
class Champion {

    private final PoisonEffect poisonEffect = new PoisonEffect();

    void receivePoison(int second, int duration) {
        poisonEffect.apply(second, duration);
    }

    int getTotalPoisonedSeconds() {
        return poisonEffect.getTotalSeconds();
    }
}

/**
 * Poison status of a champion. A new application resets the timer, so only
 * the seconds not already covered by the previous application are added.
 */
class PoisonEffect {

    /** First second at which the champion is no longer poisoned. */
    private int endSecond = 0;
    private int totalSeconds = 0;

    void apply(int second, int duration) {
        int newEndSecond = second + duration;
        int startSecond = Math.max(second, endSecond);

        totalSeconds += newEndSecond - startSecond;
        endSecond = newEndSecond;
    }

    int getTotalSeconds() {
        return totalSeconds;
    }
}
