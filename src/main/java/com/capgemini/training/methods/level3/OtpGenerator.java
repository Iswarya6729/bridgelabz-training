package com.capgemini.training.methods.level3;

/**
 * Generate ten six-digit practice OTPs and test uniqueness.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class OtpGenerator {
    // Math.random is required by this exercise, not suitable for real security OTPs.
    public static int generateOtp() {
        final int MIN_VALUE = 100000, RANGE = 900000;
        int otp = MIN_VALUE + (int) (Math.random() * RANGE);
        return otp;
    }

    public static int[] generateOtps(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Count must be positive.");
        }
        int[] otps = new int[count];
        for (int i = 0; i < otps.length; i++) {
            otps[i] = generateOtp();
        }
        return otps;
    }

    public static boolean areUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        final int OTP_COUNT = 10;
        int[] otps = generateOtps(OTP_COUNT);
        boolean unique = areUnique(otps);
        System.out.println("OTPs: " + java.util.Arrays.toString(otps));
        System.out.println("All OTPs unique: " + unique);
    }
}
