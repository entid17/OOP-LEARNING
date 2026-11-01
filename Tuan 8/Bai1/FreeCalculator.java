package Bai1;

class FeeCalculator {
    private static final double MEMBER_FEE_MULTIPLIER = 0.9;

    public double calculateFee(int hours, double hourlyRate, boolean isMember) {
        double fee = hours * hourlyRate;

        if (isMember) {
            fee = fee * MEMBER_FEE_MULTIPLIER;
        }

        return fee;
    }
}