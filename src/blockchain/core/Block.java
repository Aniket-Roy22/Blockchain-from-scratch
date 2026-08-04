package blockchain.core;

import java.util.ArrayList;
import java.util.Date;
import blockchain.crypto.HashUtil;
import blockchain.transaction.Transaction;

public class Block
{
    public String hash, prevHash;
    public String merkleRoot;
    public ArrayList<Transaction> txns = new ArrayList<>();
    private long timeStamp;
    private int nonce;

    public Block()
    {
        this.timeStamp = new Date().getTime();
    }

    public Block(String prevHash)
    {
        this.prevHash = prevHash;
        this.timeStamp = new Date().getTime();
    }

    public String calculateHash()
    {
        String payload = prevHash + Long.toString(timeStamp) + Integer.toString(nonce) + merkleRoot;
        String calculatedHash = HashUtil.applySHA256(payload);
        return calculatedHash;
    }

    public void mineBlock(int difficulty)
    {
        merkleRoot = HashUtil.getMerkleRoot(txns);
        String target = new String(new char[difficulty]).replace('\0', '0');

        while(!hash.substring(0, difficulty).equals(target))
        {
            nonce++;
            hash = calculateHash();
        }

        System.out.println("Block mined: " + hash);
    }

    public boolean addTxn(Transaction txn)
    {
        if (txn == null) return false;

        if (prevHash != "0")
        {
            if (txn.processTxn() != true)
            {
                System.out.println("Transaction processing failed.");
                return false;
            }
        }

        txns.add(txn);
        System.out.println("Transaction added to block.");

        return true;
    }
}