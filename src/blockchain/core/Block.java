package blockchain.core;

import java.util.Date;
import blockchain.crypto.HashUtil;

public class Block
{
    public String hash, prevHash;
    private String data;
    private long timeStamp;
    private int nonce;

    public Block(String data, String prevHash)
    {
        this.data = data;
        this.prevHash = prevHash;
        this.timeStamp = new Date().getTime();
        this.hash = calculateHash();
    }

    public String calculateHash()
    {
        String payload = prevHash + Long.toString(timeStamp) + Integer.toString(nonce) + data;
        String calculatedHash = HashUtil.applySHA256(payload);
        return calculatedHash;
    }

    public void mineBlock(int difficulty)
    {
        String target = new String(new char[difficulty]).replace('\0', '0');

        while(!hash.substring(0, difficulty).equals(target))
        {
            nonce++;
            hash = calculateHash();
        }

        System.out.println("Block mined: " + hash);
    }
}