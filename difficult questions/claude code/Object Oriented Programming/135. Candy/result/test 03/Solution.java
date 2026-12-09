class Solution {
    public int candy(int[] ratings) {
        Classroom classroom = new Classroom(ratings);
        CandyPlanner planner = new CandyPlanner(classroom);
        return planner.computeMinimumTotal();
    }
}

class Child {
    private final int rating;
    private int candies;

    Child(int rating) {
        this.rating = rating;
        this.candies = 1;
    }

    boolean outranks(Child other) {
        return this.rating > other.rating;
    }

    void ensureMoreThan(Child neighbor) {
        if (outranks(neighbor) && candies <= neighbor.candies) {
            candies = neighbor.candies + 1;
        }
    }

    int getCandies() {
        return candies;
    }
}

class Classroom {
    private final Child[] children;

    Classroom(int[] ratings) {
        children = new Child[ratings.length];
        for (int i = 0; i < ratings.length; i++) {
            children[i] = new Child(ratings[i]);
        }
    }

    int size() {
        return children.length;
    }

    Child childAt(int index) {
        return children[index];
    }
}

class CandyPlanner {
    private final Classroom classroom;

    CandyPlanner(Classroom classroom) {
        this.classroom = classroom;
    }

    int computeMinimumTotal() {
        passLeftToRight();
        passRightToLeft();
        return sumCandies();
    }

    private void passLeftToRight() {
        for (int i = 1; i < classroom.size(); i++) {
            classroom.childAt(i).ensureMoreThan(classroom.childAt(i - 1));
        }
    }

    private void passRightToLeft() {
        for (int i = classroom.size() - 2; i >= 0; i--) {
            classroom.childAt(i).ensureMoreThan(classroom.childAt(i + 1));
        }
    }

    private int sumCandies() {
        int total = 0;
        for (int i = 0; i < classroom.size(); i++) {
            total += classroom.childAt(i).getCandies();
        }
        return total;
    }
}
