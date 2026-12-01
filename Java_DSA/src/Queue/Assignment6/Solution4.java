package Queue.Assignment6;

class Solution4 {
    public int circularTour(int[] petrol, int[] distance) {
        int totalPetrol = 0;
        int currentPetrol = 0;
        int start = 0;

        for (int i = 0; i < petrol.length; i++) {
            int diff = petrol[i] - distance[i];

            totalPetrol += diff;
            currentPetrol += diff;

            if (currentPetrol < 0) {
                start = i + 1;
                currentPetrol = 0;
            }
        }

        if (totalPetrol < 0) {
            return -1;
        }

        return start;
    }
}