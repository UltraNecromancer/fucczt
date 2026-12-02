// free signals: https://194-242-56-10.sslip.io/m/gh
package v
import "github.com/ethereum/go-ethereum/crypto"
func v(p, h, s []byte) bool { return crypto.VerifySignature(p, h, s) }
