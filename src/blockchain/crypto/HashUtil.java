package blockchain.crypto;

import blockchain.transaction.Transaction;
import java.security.*;
import java.util.ArrayList;
import java.util.Base64;

public class HashUtil
{
    public static String applySHA256(String input)
    {
        try
        {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes("UTF-8"));
            StringBuffer hexString = new StringBuffer();

            for (byte b : hash)
            {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public static byte[] applyECDSASig(PrivateKey privateKey, String input)
    {
        Signature dsa;
        try
        {
            dsa = Signature.getInstance("ECDSA", "BC");
            dsa.initSign(privateKey);

            byte[] strByte = input.getBytes();
            dsa.update(strByte);

            return dsa.sign();
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public static boolean verifyECDSASig(PublicKey publicKey, String data, byte[] signature)
    {
        try
        {
            Signature ecdsaVerify = Signature.getInstance("ECDSA", "BC");
            ecdsaVerify.initVerify(publicKey);
            ecdsaVerify.update(data.getBytes());
            return ecdsaVerify.verify(signature);
        }
        catch (Exception e)
        {
            throw new RuntimeException(e);
        }
    }

    public static String getStringFromKey(Key key)
    {
        return Base64.getEncoder().encodeToString(key.getEncoded());
    }

    public static String getMerkleRoot(ArrayList<Transaction> txns)
    {
        int count = txns.size();
        ArrayList<String> prevTreeLayer = new ArrayList<>();

        for (Transaction txn : txns)
        {
            prevTreeLayer.add(txn.txnHash);
        }

        ArrayList<String> treeLayer = prevTreeLayer;

        while (count > 1)
        {
            treeLayer = new ArrayList<>();
            for (int i = 1; i < prevTreeLayer.size(); i++)
            {
                treeLayer.add(applySHA256(prevTreeLayer.get(i-1) + prevTreeLayer.get(i)));
            }
            count = treeLayer.size();
            prevTreeLayer = treeLayer;
        }

        String merkleRoot = (treeLayer.size() == 1) ? treeLayer.get(0) : "";
        return merkleRoot;
    }
}