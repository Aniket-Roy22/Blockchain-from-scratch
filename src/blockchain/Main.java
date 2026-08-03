package blockchain;

import blockchain.core.Block;
import blockchain.core.Blockchain;
import blockchain.crypto.HashUtil;
import blockchain.transaction.Transaction;
import blockchain.transaction.TransactionOutput;
import blockchain.wallet.Wallet;
import java.security.Security;

public class Main
{
    static void main()
    {
        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
        Blockchain chain = new Blockchain();

        System.out.println("-------------------Genesis Block-------------------\n");

        Wallet walletA = new Wallet();
        Wallet walletB = new Wallet();
        Wallet coinbase = new Wallet();

        Blockchain.genesisTxn = new Transaction(coinbase.publicKey, walletA.publicKey, 100f, null);
        Blockchain.genesisTxn.generateSignature(coinbase.privateKey);
        Blockchain.genesisTxn.txnHash = "0";
        Blockchain.genesisTxn.outputs.add(new TransactionOutput(Blockchain.genesisTxn.receiver, Blockchain.genesisTxn.value, Blockchain.genesisTxn.txnHash));
        Blockchain.UTXOs.put(Blockchain.genesisTxn.outputs.get(0).id, Blockchain.genesisTxn.outputs.get(0));

        System.out.println("Creating and Mining Genesis Block...");
        Block genesis = new Block("0");
        genesis.addTxn(Blockchain.genesisTxn);
        chain.addBlock(genesis);

        System.out.println("\n-------------------Testing-------------------");

        Block block1 = new Block(genesis.hash);
        System.out.println("\nWalletA's balance: " + walletA.getBalance());
        System.out.println("\nWalletA sending fund (40) to WalletB...");
        block1.addTxn(walletA.sendFunds(walletB.publicKey, 40f));
        chain.addBlock(block1);
        System.out.println("\nWalletA's balance is: " + walletA.getBalance());
        System.out.println("WalletB's balance is: " + walletB.getBalance());

        Block block2 = new Block(block1.hash);
        System.out.println("\nWalletA Attempting to send more funds (1000) than it has...");
        block2.addTxn(walletA.sendFunds(walletB.publicKey, 1000f));
        chain.addBlock(block2);
        System.out.println("\nWalletA's balance is: " + walletA.getBalance());
        System.out.println("WalletB's balance is: " + walletB.getBalance());

        Block block3 = new Block(block2.hash);
        System.out.println("\nWalletB is Attempting to send funds (20) to WalletA...");
        block3.addTxn(walletB.sendFunds( walletA.publicKey, 20));
        chain.addBlock(block3);
        System.out.println("\nWalletA's balance is: " + walletA.getBalance());
        System.out.println("WalletB's balance is: " + walletB.getBalance());

        System.out.println("Is Blockchain valid? " + chain.isValid());
    }
}