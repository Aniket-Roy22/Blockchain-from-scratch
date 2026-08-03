# Java Blockchain

A simple blockchain implementation built in Java to explore the core concepts behind blockchain technology. The project implements block creation, Proof of Work, transaction validation using digital signatures, and a UTXO (Unspent Transaction Output) model inspired by Bitcoin.

The goal of this project is to understand how a blockchain functions internally by implementing its core components from scratch.

---

## Features

- Block creation and chain management
- SHA-256 hashing
- Proof of Work (PoW) mining
- Configurable mining difficulty
- Merkle Root generation
- ECDSA digital signatures (Bouncy Castle)
- Wallet generation using public/private key pairs
- Transaction signing and verification
- UTXO-based transaction model
- Genesis block and genesis transaction
- Blockchain integrity validation

---

## Project Structure

```
src/
│
└── blockchain/
    │
    ├── core/
    │   ├── Block.java
    │   └── Blockchain.java
    │
    ├── crypto/
    │   └── HashUtil.java
    │
    ├── transaction/
    │   ├── Transaction.java
    │   ├── TransactionInput.java
    │   └── TransactionOutput.java
    │
    ├── wallet/
    │   └── Wallet.java
    │
    └── Main.java
```

---

## How It Works

### Blocks

Each block contains:

- Timestamp
- Previous block hash
- Current block hash
- Nonce
- Merkle Root
- List of transactions

Blocks are linked together through the previous hash, forming an immutable chain.

---

### Mining

Mining uses a simple Proof of Work algorithm.

A block is considered valid only if its SHA-256 hash begins with a specified number of leading zeros, called the difficulty.

```
0000f93d...
```

The nonce is repeatedly incremented until a valid hash is found.

---

### Transactions

Transactions transfer value between wallets.

Each transaction contains:

- Sender
- Recipient
- Amount
- Digital signature
- Inputs
- Outputs

Before being accepted into a block, every transaction is verified by checking:

- Digital signature
- Available funds
- Referenced UTXOs
- Input/output consistency

---

### Wallets

Each wallet generates an ECDSA key pair.

- Public Key → identifies the owner of funds
- Private Key → signs transactions

Funds are transferred by creating and signing transactions with the sender's private key.

---

### UTXO Model

Instead of maintaining account balances, the blockchain keeps track of unspent transaction outputs (UTXOs).

When a transaction is processed:

1. Referenced UTXOs are consumed.
2. New outputs are created.
3. The global UTXO set is updated.

Wallet balances are calculated by summing all unspent outputs owned by that wallet.

---

### Merkle Root

Each block computes a Merkle Root from all included transactions.

This provides a single cryptographic hash representing every transaction contained in the block.

---

### Chain Validation

The blockchain validates every block by checking:

- Hash correctness
- Previous hash linkage
- Proof of Work
- Transaction signatures
- UTXO consistency
- Transaction input/output values

If any block or transaction has been modified, validation fails.

---

## Technologies

- Java
- SHA-256
- ECDSA
- Bouncy Castle Cryptography Provider

---

## Running

Clone the repository:

```bash
git clone https://github.com/Aniket-Roy22/Blockchain-from-scratch.git
```

Compile and run the project using your preferred IDE (IntelliJ IDEA recommended) or the Java compiler.

---

## Future Improvements

Possible extensions include:

- Peer-to-peer networking
- Transaction fees
- Coinbase transactions
- Persistent blockchain storage
- Merkle proof generation
- Difficulty adjustment algorithm
- Multi-threaded mining
- Smart contract support
- REST API
- Graphical interface

---

## Learning Outcomes

This project demonstrates practical implementation of:

- Object-oriented programming in Java
- Cryptographic hashing
- Public-key cryptography
- Digital signatures
- Blockchain data structures
- Proof of Work consensus
- UTXO transaction model
- Merkle Trees