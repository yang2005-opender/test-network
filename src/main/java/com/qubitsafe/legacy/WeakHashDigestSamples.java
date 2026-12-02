package com.qubitsafe.legacy;

import java.security.MessageDigest;

public class WeakHashDigestSamples {

    public byte[] digestMd2(byte[] input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD2");
            return md.digest(input);
        } catch (Throwable ignored) {
            return new byte[0];
        }
    }

    public byte[] digestGost34111994(byte[] input) {
        try {
            MessageDigest md = MessageDigest.getInstance("GOST3411");
            return md.digest(input);
        } catch (Throwable ignored) {
            return new byte[0];
        }
    }

    public byte[] digestGost341194Alias(byte[] input) {
        try {
            MessageDigest md = MessageDigest.getInstance("GOST R 34.11-94");
            return md.digest(input);
        } catch (Throwable ignored) {
            return new byte[0];
        }
    }
}
