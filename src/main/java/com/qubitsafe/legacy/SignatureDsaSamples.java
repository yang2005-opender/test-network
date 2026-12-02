package com.qubitsafe.legacy;

import java.security.KeyPairGenerator;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;

public class SignatureDsaSamples {

    public void testEcNr() {
        try {
            Signature sig = Signature.getInstance("ECNR");
            sig.getAlgorithm();
            Signature.getInstance("SHA256withECNR");
        } catch (Throwable ignored) {
        }
    }

    public void testEcdsa192And224() {
        try {
            KeyPairGenerator kpg192 = KeyPairGenerator.getInstance("EC");
            kpg192.initialize(new ECGenParameterSpec("secp192r1"));
            kpg192.generateKeyPair();
            Signature.getInstance("SHA1withECDSA");

            KeyPairGenerator kpg224 = KeyPairGenerator.getInstance("EC");
            kpg224.initialize(new ECGenParameterSpec("secp224r1"));
            kpg224.generateKeyPair();
            Signature.getInstance("SHA224withECDSA");
        } catch (Throwable ignored) {
        }
    }

    public void testDstu4145() {
        try {
            KeyPairGenerator kpg = KeyPairGenerator.getInstance("DSTU4145");
            kpg.generateKeyPair();
            Signature.getInstance("DSTU4145");
        } catch (Throwable ignored) {
        }
    }
}
