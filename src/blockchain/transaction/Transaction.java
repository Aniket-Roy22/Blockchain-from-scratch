package blockchain.transaction;

import blockchain.crypto.HashUtil;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.ArrayList;

public class Transaction
{
    public String txnHash;
    public PublicKey sender, receiver;
    public float value;
    public byte[] signature;

    public ArrayList<TransactionInput> inputs = new ArrayList<>();
    public ArrayList<TransactionOutput> outputs = new ArrayList<>();

    private static int sequence = 0;

    public Transaction(PublicKey from, PublicKey to, float value, ArrayList<TransactionInput> inputs)
    {
        this.sender = from;
        this.receiver = to;
        this.value = value;
        this.inputs = inputs;
        this.txnHash = calculateHash();
    }

    private String calculateHash()
    {
        sequence++;
        String payload = HashUtil.getStringFromKey(sender) + HashUtil.getStringFromKey(receiver) + Float.toString(value) + sequence;
        return HashUtil.applySHA256(payload);
    }

    public void generateSignature(PrivateKey privateKey)
    {
        String payload = HashUtil.getStringFromKey(sender) + HashUtil.getStringFromKey(receiver) + Float.toString(value);
        signature = HashUtil.applyECDSASig(privateKey, payload);
    }

    public boolean verifySignature()
    {
        String payload = HashUtil.getStringFromKey(sender) + HashUtil.getStringFromKey(receiver) + Float.toString(value);
        return HashUtil.verifyECDSASig(sender, payload, signature);
    }
}