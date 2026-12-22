# Mobile Money Wallet

## Question 1: Encapsulation

This project demonstrates encapsulation in Java using a
Mobile Money Wallet system.

### Why there is no setBalance()

There is no setBalance() method because users should not
be allowed to change their wallet balance directly.

All balance changes must happen through deposit(),
withdraw(), and transfer() methods. These methods check
the rules before changing the balance.

### Why there is no getPin()

There is no getPin() method because the PIN is private
and confidential. Allowing other classes to read it
would create a security risk.

### What could go wrong if balance were public?

If balance were public, any programmer could change
the wallet balance directly without depositing or
withdrawing money.

For example, someone could increase their balance
without actually depositing money.

This would make the wallet insecure and unreliable.

### Conclusion

Encapsulation protects important data by making fields
private and allowing access through controlled methods.