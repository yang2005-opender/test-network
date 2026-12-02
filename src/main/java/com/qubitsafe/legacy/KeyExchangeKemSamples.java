package com.qubitsafe.legacy;

import java.security.KeyPairGenerator;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;

public class KeyExchangeKemSamples {

    public void testElGamal() {
        try {
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("ElGamal");
            kpg.initialize(2048);
            kpg.generateKeyPair();
            Cipher.getInstance("ElGamal/None/PKCS1Padding");
        } catch (Throwable ignored) {
        }
    }

    public void testMqv() {
        try {
            KeyAgreement ka = KeyAgreement.getInstance("ECMQV");
            ka.generateSecret();
            KeyAgreement.getInstance("MQV");
        } catch (Throwable ignored) {
        }
    }

    public void testDlies() {
        try {
            Cipher cipher = Cipher.getInstance("IES");
            cipher.getAlgorithm();
            Cipher.getInstance("DLIES");
        } catch (Throwable ignored) {
        }
    }
}
