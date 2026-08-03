package blockchain.transaction;

public class TransactionInput
{
    public String txnOutputId;
    public TransactionOutput UTXO;

    public TransactionInput(String txnOutputId)
    {
        this.txnOutputId = txnOutputId;
    }
}