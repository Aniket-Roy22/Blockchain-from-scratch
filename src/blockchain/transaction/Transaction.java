package blockchain.transaction;

import blockchain.core.Blockchain;
import blockchain.crypto.HashUtil;
import javax.swing.text.html.BlockView;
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
    }

    private String calculateHash()
    {
        sequence++;
        String payload = HashUtil.getStringFromKey(sender) + HashUtil.getStringFromKey(receiver) + Float.toString(value) + sequence;
        return HashUtil.applySHA256(payload);
    }

    public boolean processTxn()
    {
        if(!verifySignature())
        {
            System.out.println("Transaction signature not verifiable.");
            return false;
        }

        for(TransactionInput i : inputs)
        {
            i.UTXO = Blockchain.UTXOs.get(i.txnOutputId);
        }

        if(getInputsValue() < Blockchain.minTxn)
        {
            System.out.println("Transaction inputs too small: " + getInputsValue());
            return false;
        }

        float leftOver = getInputsValue() - value;
        txnHash = calculateHash();
        outputs.add(new TransactionOutput(this.receiver, this.value, this.txnHash));
        outputs.add(new TransactionOutput(this.sender, leftOver, this.txnHash));

        for (TransactionOutput o : outputs)
        {
            Blockchain.UTXOs.put(o.id, o);
        }

        for (TransactionInput i : inputs) {
            if (i.UTXO == null) continue;
            Blockchain.UTXOs.remove(i.UTXO.id);
        }

        return true;
    }

    public float getInputsValue()
    {
        float total = 0;
        for (TransactionInput i : inputs)
        {
            if(i.UTXO == null) continue;
            total += i.UTXO.value;
        }
        return total;
    }

    public float getOutputsValue()
    {
        float total = 0;
        for (TransactionOutput o : outputs)
        {
            total += o.value;
        }
        return total;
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