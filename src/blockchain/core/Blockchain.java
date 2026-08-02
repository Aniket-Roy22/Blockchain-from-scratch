package blockchain.core;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

public class Blockchain
{
    private final ArrayList<Block> blockchain;

    public Blockchain()
    {
        blockchain = new ArrayList<>();
    }

    public void addBlock(String data)
    {
        String prevHash;

        if(blockchain.isEmpty()) prevHash = "0";
        else prevHash = blockchain.getLast().hash;

        blockchain.add(new Block(data, prevHash));
    }

    public String getChain()
    {
        String json = new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
        return json;
    }
}