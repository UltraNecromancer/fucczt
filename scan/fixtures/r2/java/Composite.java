// free signals: https://194-242-56-10.sslip.io/m/gh
Signature s = Signature.getInstance("MLDSA65-ECDSA-P256-SHA512", "BC");
ECKey k = new ECKeyGenerator(Curve.P_256).generate();
