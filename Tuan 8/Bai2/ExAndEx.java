package Bai2;

public class ExAndEx {
    private static final double SOCIAL_INSURANCE_RATE = 0.08;
    private static final double HEALTH_INSURANCE_RATE = 0.015;

    private static final double PERSONAL_DEDUCTION = 11000000;

    private static final double FIRST_TAX_THRESHOLD = 5000000;
    private static final double SECOND_TAX_THRESHOLD = 10000000;

    private static final double FIRST_TAX_RATE = 0.05;
    private static final double SECOND_TAX_RATE = 0.10;

    private static final double TAX_AT_FIRST_THRESHOLD = 250000;
    private static final double TAX_AT_SECOND_THRESHOLD = 750000;
    private static final double NO_TAX = 0;

    public static void main(String[] args) {
        ExAndEx payroll = new ExAndEx();

        String name = "Nguyễn Văn An";
        double baseSalary = 30000000;
        int workDays = 26;
        int totalDays = 26;
        double taxRate = 0.15;
        double bonus = 2000000;

        System.out.println("TRƯỚC REFACTOR");
        payroll.printPayrollBefore(
                name, baseSalary, workDays, totalDays, taxRate, bonus
        );

        System.out.println();

        System.out.println("SAU REFACTOR");
        payroll.printPayroll(
                name, baseSalary, workDays, totalDays, taxRate, bonus
        );
    }

    public void printPayrollBefore(
            String name,
            double baseSalary,
            int workDays,
            int totalDays,
            double taxRate,
            double bonus
    ) {
        System.out.println("=== BẢNG LƯƠNG ===");
        System.out.println("Nhân viên: " + name);

        double actualSalary = baseSalary * workDays / totalDays;

        double insurance =
                actualSalary * 0.08 + actualSalary * 0.015;

        double taxableIncome = actualSalary - insurance - 11000000;
        double tax = 0;

        if (taxableIncome > 0) {
            if (taxableIncome <= 5000000) {
                tax = taxableIncome * 0.05;
            } else if (taxableIncome <= 10000000) {
                tax = 250000 + (taxableIncome - 5000000) * 0.10;
            } else {
                tax = 750000 + (taxableIncome - 10000000) * taxRate;
            }
        }

        double netSalary = actualSalary - insurance - tax + bonus;

        System.out.println("Lương cơ bản: " + baseSalary);
        System.out.println("Ngày công: " + workDays + "/" + totalDays);
        System.out.println("Lương thực tế: " + actualSalary);
        System.out.println("Bảo hiểm: " + insurance);
        System.out.println("Thuế TNCN: " + tax);
        System.out.println("Thưởng: " + bonus);
        System.out.println("Thực nhận: " + netSalary);
    }

    public void printPayroll(
            String name,
            double baseSalary,
            int workDays,
            int totalDays,
            double taxRate,
            double bonus
    ) {
        printHeader(name);

        double actualSalary =
                calculateActualSalary(baseSalary, workDays, totalDays);

        double insurance = calculateInsurance(actualSalary);

        double tax = calculateTax(actualSalary, insurance, taxRate);

        double netSalary =
                calculateNetSalary(actualSalary, insurance, tax, bonus);

        printDetails(
                baseSalary, workDays, totalDays,
                actualSalary, insurance, tax, bonus, netSalary
        );
    }

    private double calculateActualSalary(
            double baseSalary,
            int workDays,
            int totalDays
    ) {
        return baseSalary * workDays / totalDays;
    }

    private double calculateInsurance(double actualSalary) {
        double socialInsurance =
                actualSalary * SOCIAL_INSURANCE_RATE;

        double healthInsurance =
                actualSalary * HEALTH_INSURANCE_RATE;

        return socialInsurance + healthInsurance;
    }

    private double calculateTax(
            double actualSalary,
            double insurance,
            double taxRate
    ) {
        double taxableIncome =
                actualSalary - insurance - PERSONAL_DEDUCTION;

        if (taxableIncome <= NO_TAX) {
            return NO_TAX;
        }

        if (taxableIncome <= FIRST_TAX_THRESHOLD) {
            return taxableIncome * FIRST_TAX_RATE;
        }

        if (taxableIncome <= SECOND_TAX_THRESHOLD) {
            return TAX_AT_FIRST_THRESHOLD
                    + (taxableIncome - FIRST_TAX_THRESHOLD)
                    * SECOND_TAX_RATE;
        }

        return TAX_AT_SECOND_THRESHOLD
                + (taxableIncome - SECOND_TAX_THRESHOLD) * taxRate;
    }

    private double calculateNetSalary(
            double actualSalary,
            double insurance,
            double tax,
            double bonus
    ) {
        return actualSalary - insurance - tax + bonus;
    }

    private void printHeader(String name) {
        System.out.println("=== BẢNG LƯƠNG ===");
        System.out.println("Nhân viên: " + name);
    }

    private void printDetails(
            double baseSalary,
            int workDays,
            int totalDays,
            double actualSalary,
            double insurance,
            double tax,
            double bonus,
            double netSalary
    ) {
        System.out.println("Lương cơ bản: " + baseSalary);
        System.out.println("Ngày công: " + workDays + "/" + totalDays);
        System.out.println("Lương thực tế: " + actualSalary);
        System.out.println("Bảo hiểm: " + insurance);
        System.out.println("Thuế TNCN: " + tax);
        System.out.println("Thưởng: " + bonus);
        System.out.println("Thực nhận: " + netSalary);
    }
}