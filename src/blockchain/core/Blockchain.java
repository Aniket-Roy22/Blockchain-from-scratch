package blockchain.core;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

public class Blockchain
{
    private static ArrayList<Block> blockchain;
    public static int difficulty = 5;

    public Blockchain()
    {
        blockchain = new ArrayList<>();
    }

    public void addBlock(String data)
    {
        String prevHash;

        if(blockchain.isEmpty()) prevHash = "0";
        else prevHash = blockchain.getLast().hash;

        Block block = new Block(data, prevHash);
        System.out.println("Mining block...");
        block.mineBlock(difficulty);
        blockchain.add(block);
    }

    public boolean isValid()
    {
        Block currentBlock, prevBlock;
        String hashTarget = new String(new char[difficulty]).replace('\0', '0');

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

            if(!currentBlock.hash.substring(0, difficulty).equals(hashTarget))
            {
                System.out.println("Unmined block");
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