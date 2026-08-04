package blockchain.wallet;

import blockchain.core.Blockchain;
import blockchain.transaction.Transaction;
import blockchain.transaction.TransactionInput;
import blockchain.transaction.TransactionOutput;

import java.awt.desktop.SystemSleepEvent;
import java.security.*;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Wallet
{
    public PublicKey publicKey;
    public PrivateKey privateKey;
    public static HashMap<String, TransactionOutput> UTXOs = new HashMap<>();

    public Wallet()
    {
        generateKeyPair();
    }

    public void generateKeyPair()
    {
        try
        {
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("ECDSA", "BC");
            SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
            ECGenParameterSpec ecSpec = new ECGenParameterSpec("prime192v1");

            keyGen.initialize(ecSpec, random);
            KeyPair keyPair = keyGen.generateKeyPair();

            publicKey = keyPair.getPublic();
            privateKey = keyPair.getPrivate();
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public float getBalance()
    {
        float total = 0;

        for (Map.Entry<String, TransactionOutput> item : Blockchain.UTXOs.entrySet())
        {
            TransactionOutput UTXO = item.getValue();

            if (UTXO.isMine(publicKey))
            {
                UTXOs.putIfAbsent(UTXO.id, UTXO);
                total += UTXO.value;
            }
        }

        return total;
    }

    public Transaction sendFunds(PublicKey receiver, float value)
    {
        if (getBalance() < value)
        {
            System.out.println("Not enough funds.");
            return null;
        }

        ArrayList<TransactionInput> inputs = new ArrayList<>();
        float total = 0;

        for (Map.Entry<String, TransactionOutput> item : UTXOs.entrySet())
        {
            TransactionOutput UTXO = item.getValue();
            total += UTXO.value;
            inputs.add(new TransactionInput(UTXO.id));
            if (total >= value) break;
        }

        Transaction txn = new Transaction(publicKey, receiver, value, inputs);
        txn.generateSignature(privateKey);

        for (TransactionInput input : inputs)
        {
            UTXOs.remove(input.txnOutputId);
        }

        return txn;
    }
}