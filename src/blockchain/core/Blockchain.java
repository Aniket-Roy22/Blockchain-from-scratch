package blockchain.core;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

public class Blockchain
{
    private static ArrayList<Block> blockchain;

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

    public Boolean isValid()
    {
        Block currentBlock, prevBlock;

        for (int i = 1; i < blockchain.size(); i++)
        {
            currentBlock = blockchain.get(i);
            prevBlock = blockchain.get(i-1);

            if(!currentBlock.hash.equals(currentBlock.calculateHash()))
            {
                System.out.println("Current hash not equal.");
                return false;
            }

            if(!currentBlock.prevHash.equals(prevBlock.hash))
            {
                System.out.println("Previous hash not equal.");
                return false;
            }
        }

        return true;
    }

    public String getChain()
    {
        return new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
    }
}