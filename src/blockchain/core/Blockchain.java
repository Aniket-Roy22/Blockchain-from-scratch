package blockchain.core;

import java.util.ArrayList;
import java.util.HashMap;
import blockchain.transaction.Transaction;
import blockchain.transaction.TransactionInput;
import blockchain.transaction.TransactionOutput;
import com.google.gson.GsonBuilder;

public class Blockchain
{
    private static ArrayList<Block> blockchain;
    public static HashMap<String, TransactionOutput> UTXOs = new HashMap<>();
    public static int difficulty = 5;
    public static float minTxn = 0.1f;
    public static Transaction genesisTxn;

    public Blockchain()
    {
        blockchain = new ArrayList<>();
    }

    public void addBlock(Block block)
    {
        String prevHash;

        if(blockchain.isEmpty())
        {
            block.prevHash = "0";
        }
        else
        {
            block.prevHash = blockchain.getLast().hash;
        }

        block.hash = block.calculateHash();
        System.out.println("Mining block...");
        block.mineBlock(difficulty);
        blockchain.add(block);
    }

    public boolean isValid()
    {
        Block currentBlock, prevBlock;
        String hashTarget = new String(new char[difficulty]).replace('\0', '0');
        HashMap<String, TransactionOutput> tempUTXOs = new HashMap<>();
        tempUTXOs.put(genesisTxn.outputs.get(0).id, genesisTxn.outputs.get(0));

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

            TransactionOutput tempOutput;
            for (int t = 0; t < currentBlock.txns.size(); t++)
            {
                Transaction currentTxn = currentBlock.txns.get(t);

                if (!currentTxn.verifySignature())
                {
                    System.out.println("Signature on Transaction(" + t + ") is Invalid");
                    return false;
                }

                if (currentTxn.getInputsValue() != currentTxn.getOutputsValue())
                {
                    System.out.println("Inputs are not equal to outputs on Transaction(" + t + ")");
                    return false;
                }

                for (TransactionInput input : currentTxn.inputs)
                {
                    tempOutput = tempUTXOs.get(input.txnOutputId);

                    if(tempOutput == null)
                    {
                        System.out.println("Referenced input on Transaction(" + t + ") is Missing");
                        return false;
                    }

                    if(input.UTXO.value != tempOutput.value)
                    {
                        System.out.println("Referenced input Transaction(" + t + ") value is Invalid");
                        return false;
                    }

                    tempUTXOs.remove(input.txnOutputId);
                }

                for (TransactionOutput output: currentTxn.outputs)
                {
                    tempUTXOs.put(output.id, output);
                }

                if (currentTxn.outputs.get(0).receiver != currentTxn.receiver)
                {
                    System.out.println("Transaction(" + t + ") output reciepient is not who it should be");
                    return false;
                }

                if (currentTxn.outputs.get(1).receiver != currentTxn.sender)
                {
                    System.out.println("Transaction(" + t + ") output 'change' is not sender.");
                    return false;
                }
            }
        }

        return true;
    }

    public String getChain()
    {
        return new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
    }
}