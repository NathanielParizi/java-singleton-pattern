# Singleton in Java

**Pattern type:** Creational (GoF).

An enum supplies one metrics registry per defining class loader. An atomic counter records events.

## Design tradeoff

A shared registry is simple to access but shares state across callers and tests.

## Big O complexity

Increment and read are O(1) operations in the uncontended example, using O(1) storage.

## Run the example and tests

```sh
javac SingletonExample.java PatternTest.java
java SingletonExample
java -ea PatternTest
```

Example output

```text
1
```
