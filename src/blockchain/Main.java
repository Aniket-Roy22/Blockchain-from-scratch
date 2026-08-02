package blockchain;

import blockchain.core.Block;

public class Main
{
    static void main(String[] args)
    {
        Block genesisBlock = new Block("Genesis Block", "0");
        System.out.println("Block1 Hash: " + genesisBlock.hash);

        Block block2 = new Block("Block 2", genesisBlock.hash);
        System.out.println("Block2 Hash: " + block2.hash);

        Block block3 = new Block("Block 3", block2.hash);
        System.out.println("Block3 Hash: " + block3.hash);
    }
}