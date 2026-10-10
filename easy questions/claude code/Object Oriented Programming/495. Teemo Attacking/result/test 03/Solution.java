/**
 * 495. Teemo Attacking
 *
 * Object-oriented solution: the poison effect applied to the target is modeled
 * as an object that knows when it expires, and the target accumulates the time
 * it has spent poisoned as attacks are received.
 */
class Solution {

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries == null || timeSeries.length == 0 || duration <= 0) {
            return 0;
        }

        Champion ashe = new Champion();
        Attacker teemo = new Attacker(duration);

        for (int second : timeSeries) {
            teemo.attack(ashe, second);
        }

        return ashe.getTotalPoisonedSeconds();
    }
}

/** The one who attacks, applying a poison of fixed duration on every hit. */
class Attacker {

    private final int poisonDuration;

    Attacker(int poisonDuration) {
        this.poisonDuration = poisonDuration;
    }

    void attack(Champion target, int second) {
        target.receivePoison(new PoisonEffect(second, poisonDuration));
    }
}

/** A poison effect covering the half-open interval [start, end). */
class PoisonEffect {

    private final int start;
    private final int end;

    PoisonEffect(int start, int duration) {
        this.start = start;
        this.end = start + duration;
    }

    int getStart() {
        return start;
    }

    int getEnd() {
        return end;
    }

    int length() {
        return end - start;
    }

    /** Seconds of this effect that had not yet elapsed when the next one began. */
    int secondsCutShortBy(PoisonEffect next) {
        return Math.max(0, end - next.getStart());
    }
}

/** The target of the attacks, which keeps track of how long it has been poisoned. */
class Champion {

    private PoisonEffect activePoison;
    private int totalPoisonedSeconds;

    void receivePoison(PoisonEffect poison) {
        if (activePoison != null) {
            // The new attack resets the timer, so the overlap must not be counted twice.
            totalPoisonedSeconds -= activePoison.secondsCutShortBy(poison);
        }
        totalPoisonedSeconds += poison.length();
        activePoison = poison;
    }

    int getTotalPoisonedSeconds() {
        return totalPoisonedSeconds;
    }
}
