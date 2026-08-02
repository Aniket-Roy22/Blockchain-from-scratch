package blockchain;

import blockchain.core.Blockchain;

public class Main
{
    static void main(String[] args)
    {
        Blockchain chain = new Blockchain();

        chain.addBlock("Genesis Block");
        chain.addBlock("Block 1");
        chain.addBlock("Block 2");

        System.out.println(chain.getChain());
        if(chain.isValid()) System.out.println("Valid Chain.");
        else System.out.println("Invalid Chain.");
    }
}