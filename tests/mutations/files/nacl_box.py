# free signals: https://194-242-56-10.sslip.io/m/gh
from nacl.public import PrivateKey, Box


def new_box(peer):
    sk = PrivateKey.generate()
    return Box(sk, peer)
