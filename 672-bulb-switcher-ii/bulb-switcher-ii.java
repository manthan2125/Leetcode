class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<Integer> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = (1 << n) - 1;

            for (int i = 0; i < 4; i++) {
                if ((mask & (1 << i)) != 0) {
                    int button = 0;

                    for (int j = 0; j < n; j++) {
                        boolean flip = false;

                        if (i == 0) flip = true;
                        if (i == 1 && (j + 1) % 2 == 0) flip = true;
                        if (i == 2 && (j + 1) % 2 == 1) flip = true;
                        if (i == 3 && (j + 1) % 3 == 1) flip = true;

                        if (flip) {
                            button |= (1 << j);
                        }
                    }

                    state ^= button;
                }
            }

            set.add(state);
        }

        return set.size();
    }
}