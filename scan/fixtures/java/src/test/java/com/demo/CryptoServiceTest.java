// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.demo;

import java.security.KeyPairGenerator;

class CryptoServiceTest {
    void keys() throws Exception {
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("DSA");
        kpg.initialize(1024);
    }
}
