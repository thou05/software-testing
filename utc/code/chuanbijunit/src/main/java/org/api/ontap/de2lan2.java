package org.api.ontap;

public class de2lan2 {
    double calculateElectricityBill(double[] kwhUsages, int customerType) {
        if (kwhUsages == null) {
            return -1;
        }
        double totalKwh = 0;
        int highUsageMonths = 0;
        int i = 0;
        while (i < kwhUsages.length) {
            if (kwhUsages[i] < 0) {
                return -2; // Dữ liệu số điện âm không hợp lệ
            }
            totalKwh += kwhUsages[i];
            if (kwhUsages[i] >= 300) {
                highUsageMonths++;
            }
            i++;
        }
        double bill = 0;
        if (customerType == 1) {
            bill = totalKwh * (totalKwh > 500 ? 3000 : 2500);
        } else if (customerType == 2) {
            bill = totalKwh * 2000 - (highUsageMonths >= 3 ? 100000 : 0);
        } else {
            return -3; // Loại khách hàng không hợp lệ
        }

        if (bill < 50000 && bill > 0) {
            bill = 50000;
        }

        return bill;
    }
}



