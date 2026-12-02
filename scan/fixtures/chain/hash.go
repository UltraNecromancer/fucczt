// free signals: https://194-242-56-10.sslip.io/m/gh
package hash
import "github.com/ethereum/go-ethereum/crypto"
func h(b []byte) []byte { return crypto.Keccak256(b) }
