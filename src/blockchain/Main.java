package blockchain;

import blockchain.core.Blockchain;
import blockchain.crypto.HashUtil;
import blockchain.transaction.Transaction;
import blockchain.wallet.Wallet;
import java.security.Security;

public class Main
{
    static void main()
    {
        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
        Blockchain chain = new Blockchain();
        Wallet walletA = new Wallet();
        Wallet walletB = new Wallet();

        System.out.println("-------------------Blockchain Stuff-------------------");

        chain.addBlock("Genesis Block");
        chain.addBlock("Block 1");
        chain.addBlock("Block 2");

        if(chain.isValid()) System.out.println("Valid Chain.");
        else System.out.println("Invalid Chain.");

        System.out.println("The Blockchain:");
        System.out.println(chain.getChain());

        System.out.println("-------------------Wallet/Txn Stuff-------------------");

        System.out.println("Public Key: " + HashUtil.getStringFromKey(walletA.publicKey));
        System.out.println("Private Key: " + HashUtil.getStringFromKey(walletA.privateKey));

        Transaction txn = new Transaction(walletA.publicKey, walletB.publicKey, 5, null);
        txn.generateSignature(walletA.privateKey);

        System.out.println("Is transaction valid? " + txn.verifySignature());
    }
}