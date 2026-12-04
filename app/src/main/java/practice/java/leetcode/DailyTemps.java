package practice.java.leetcode;

public class DailyTemps {

    public int[] dailyTemperatures(int[] temps) {
        if (temps.length == 1)
            return new int[] { 0 };

        var answer = new int[temps.length];

        for (int i = 0; i < temps.length - 1; i++) {
            var ptr = i + 1;
            var done = false;
            while (ptr < temps.length) {
                if (temps[ptr] > temps[i]) {
                    answer[i] = ptr - i;
                    done = true;
                    break;
                } else {
                    ptr++;
                }
            }
            if (!done)
                answer[i] = 0;
        }

        return answer;
    }
}
