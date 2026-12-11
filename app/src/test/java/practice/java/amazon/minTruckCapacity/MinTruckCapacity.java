package practice.java.amazon.minTruckCapacity;

public class MinTruckCapacity {

    public int minShipCapacity(int[] weights, int days) {

        int sum = 0;
        int left = 0;
        for (var weight : weights) {
            sum += weight;
            if (weight > left) {
                left = weight;
            }
        }

        int right = sum;

        while (left < right) {
            int mid = left + ((right - left) / 2);
            if (works(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private boolean works(int[] weights, int days, int capacity) {
        int currSum = 0;
        int currDays = 1;
        for (int i = 0; i < weights.length; i++) {
            if (weights[i] > capacity)
                return false;
            if (weights[i] + currSum > capacity) {
                currSum = weights[i];
                currDays++;
            } else {
                currSum += weights[i];
            }
        }
        return currDays <= days;
    }

}

/*
 * weights = new int[]{1, 2, 3, 4, 5};
 * days = 3;
 * 
 * answer = 6
 */