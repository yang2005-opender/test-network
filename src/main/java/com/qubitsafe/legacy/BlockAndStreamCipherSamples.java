package com.qubitsafe.legacy;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

public class BlockAndStreamCipherSamples {

    public void testLea() {
        try {
            KeyGenerator kg = KeyGenerator.getInstance("LEA");
            kg.init(256);
            kg.generateKey();
            Cipher cipher = Cipher.getInstance("LEA/CBC/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(new byte[32], "LEA"));
        } catch (Throwable ignored) {
        }
    }

    public void testSkipjack() {
        try {
            Cipher cipher = Cipher.getInstance("SKIPJACK");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(new byte[10], "SKIPJACK"));
        } catch (Throwable ignored) {
        }
    }

    public void testTea() {
        try {
            Cipher cipher = Cipher.getInstance("TEA");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(new byte[16], "TEA"));
        } catch (Throwable ignored) {
        }
    }

    public void testGrain() {
        try {
            Cipher cipher = Cipher.getInstance("Grain128");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(new byte[16], "Grain128"));
            Cipher.getInstance("Grainv1");
        } catch (Throwable ignored) {
        }
    }

    public void testZuc() {
        try {
            Cipher cipher = Cipher.getInstance("ZUC-256");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(new byte[32], "ZUC-256"));
            Cipher.getInstance("ZUC-128");
        } catch (Throwable ignored) {
        }
    }

    public void testSnow3g() {
        try {
            Cipher cipher = Cipher.getInstance("SNOW3G");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(new byte[16], "SNOW3G"));
        } catch (Throwable ignored) {
        }
    }
}
