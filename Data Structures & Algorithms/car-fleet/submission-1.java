class Solution {

    record Car(int position, int speed) {}

    public int carFleet(int target, int[] position, int[] speed) {
        Car[] cars = new Car[position.length];
        for (int i = 0; i < position.length; i++) {
            cars[i] = new Car(position[i], speed[i]);
        }
        Arrays.sort(cars, (a, b) -> b.position - a.position);
        // System.out.println(Arrays.toString(cars));
        Deque<Double> times = new ArrayDeque<>();
        for (int i = 0; i < cars.length; i++) {
            double time = (double) (target - cars[i].position()) / cars[i].speed();
            // System.out.println(time);
            if (times.isEmpty() || times.peek() < time) {
                times.push(time);
            }
        }
        return times.size();
    }
}
