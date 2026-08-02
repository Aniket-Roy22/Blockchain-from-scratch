package blockchain.core;

import java.util.Date;
import blockchain.crypto.HashUtil;

public class Block
{
    public String hash, prevHash;
    private String data;
    private long timeStamp;

    public Block(String data, String prevHash)
    {
        this.data = data;
        this.prevHash = prevHash;
        this.timeStamp = new Date().getTime();
        this.hash = calculateHash();
    }

    public String calculateHash()
    {
        String payload = prevHash + Long.toString(timeStamp) + data;
        String calculatedHash = HashUtil.applySHA256(payload);
        return calculatedHash;

    }
}