// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
use solana_sdk::signer::keypair::read_keypair_file;
use bitcoin::Amount; // not secp256k1
use k256::ecdh::EphemeralSecret;
pub(in crate::wallet) use k256::SecretKey;
use alloy::{signers::local::PrivateKeySigner};
