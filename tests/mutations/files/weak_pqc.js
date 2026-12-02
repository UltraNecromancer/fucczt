// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
const crypto = require('crypto');

const kem = crypto.generateKeyPairSync('ml-kem-512');
const sig = crypto.generateKeyPairSync('ml-dsa-44');
module.exports = { kem, sig };
