package blockchain.transaction;

import java.security.PublicKey;
import blockchain.crypto.HashUtil;

public class TransactionOutput
{
    public String id;
    public PublicKey receiver;
    public float value;
    public String parentTxnHash;

    public  TransactionOutput(PublicKey receiver, float value, String parentTxnHash)
    {
        this.receiver = receiver;
        this.value = value;
        this.parentTxnHash = parentTxnHash;
        this.id = HashUtil.applySHA256(HashUtil.getStringFromKey(receiver) + Float.toString(value) + parentTxnHash);
    }

    public boolean isMine(PublicKey publicKey)
    {
        return (publicKey == receiver);
    }
}