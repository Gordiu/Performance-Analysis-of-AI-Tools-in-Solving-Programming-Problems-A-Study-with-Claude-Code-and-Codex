class Solution {

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        Poison poison = new Poison(duration);
        Enemy ashe = new Enemy();
        Hero teemo = new Hero(poison);

        for (int second : timeSeries) {
            teemo.attack(ashe, second);
        }

        return ashe.getTotalPoisonedSeconds();
    }

    /** The poison effect applied by an attack. */
    private static class Poison {
        private final int duration;

        Poison(int duration) {
            this.duration = duration;
        }

        /** First second at which a poison applied at {@code second} is no longer active. */
        int expirationAfter(int second) {
            return second + duration;
        }
    }

    /** The attacker, which poisons its target on every attack. */
    private static class Hero {
        private final Poison poison;

        Hero(Poison poison) {
            this.poison = poison;
        }

        void attack(Enemy target, int second) {
            target.receivePoison(poison, second);
        }
    }

    /** The target, which keeps track of how long it has been poisoned. */
    private static class Enemy {
        private int totalPoisonedSeconds = 0;
        private int poisonedUntil = 0;

        void receivePoison(Poison poison, int second) {
            int newExpiration = poison.expirationAfter(second);
            // Only the seconds not already covered by the previous poison are counted.
            int poisonStart = Math.max(second, poisonedUntil);

            totalPoisonedSeconds += newExpiration - poisonStart;
            poisonedUntil = newExpiration;
        }

        int getTotalPoisonedSeconds() {
            return totalPoisonedSeconds;
        }
    }
}
