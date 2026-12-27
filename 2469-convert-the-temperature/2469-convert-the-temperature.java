class Solution {
    public double[] convertTemperature(double celsius) {
        double kelvin = 273.15 + celsius;
        double fahrenheit = celsius * 1.80 + 32.00;
        return new double[]{kelvin, fahrenheit};
    }
}