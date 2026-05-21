# Task 2 Analysis

## 1. What is the exact cause of ConcurrentModificationException in Java?

 ConcurrentModificationException happens when we change a collection while looping through it using a for-each loop or iterator.
 We should not add or remove elements directly from the collection during iteration because Java detects the change and throws this exception.

## 2. What code pattern at line 142 most likely triggered this error?

At line 142, the code most likely removed elements directly from a collection while iterating over it.
Eg:
for (Transaction t : transactions) {
    if (condition) {
        transactions.remove(t);
    }
}
This modification during iteration caused the exception.


## 3. Provide the minimal code change that resolves this safely.

Code fix:

Iterator<Transaction> itr = transactions.iterator();

while (itr.hasNext()) {
    Transaction t = itr.next();

    if (condition) {
        itr.remove();
    }
}
While looping through the list, we should not remove items directly using list.remove().
Instead, we should use iterator.remove() because the iterator safely handles the removal without breaking the loop.
