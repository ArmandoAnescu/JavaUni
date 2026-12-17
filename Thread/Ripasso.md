# Piped Communication

Java `PipedInputStream`/`PipedOutputStream` can be used to exchange data between threads in the same process.

## Setup

```java
PipedInputStream pis = new PipedInputStream();
PipedOutputStream pos = new PipedOutputStream();

pis.connect(pos); // or pos.connect(pis)
```

The sender writes to `PipedOutputStream`, while the receiver reads from `PipedInputStream`.

## 1. Buffered text

```java
// Sender
BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(pos, StandardCharsets.UTF_8));
writer.write("temperature=" + temperature);
writer.newLine();
writer.flush();

// Receiver
BufferedReader reader = new BufferedReader(new InputStreamReader(pis, StandardCharsets.UTF_8));
String message = reader.readLine();
```

**Explanation:** `BufferedWriter` and `BufferedReader` exchange text line by line. `newLine()` marks the end of a message, `readLine()` reads it, and `flush()` sends buffered data immediately.

## 2. Primitive data

```java
// Sender
DataOutputStream output = new DataOutputStream(pos);
output.writeFloat(temperature);
output.flush();

// Receiver
DataInputStream input = new DataInputStream(pis);
float temperature = input.readFloat();
```

**Explanation:** `DataOutputStream` and `DataInputStream` exchange primitive values with a portable binary representation. `writeFloat()` and `readFloat()` must be used in the same order.

## 3. Serialized objects

```java
// Sender
Message message = new Message(temperature);
try (ObjectOutputStream output = new ObjectOutputStream(pos)) {
    output.writeObject(message);
    output.flush();
}

// Receiver
try (ObjectInputStream input = new ObjectInputStream(pis)) {
    Message message = (Message) input.readObject();
    System.out.println(message);
} catch (IOException | ClassNotFoundException exception) {
    exception.printStackTrace();
}
```

**Explanation:** `ObjectOutputStream` serializes a Java object, and `ObjectInputStream` reconstructs it. The object class must implement `Serializable`, and the receiver must handle I/O and deserialization exceptions.

## Raw byte reading

```java
byte[] buffer = new byte[128];
int bytesRead;

while ((bytesRead = pis.read(buffer)) > 0) {
    String received = new String(buffer, 0, bytesRead, StandardCharsets.UTF_8);
    float temperature = Float.parseFloat(received);
}
```

**Explanation:** `read(buffer)` returns the number of bytes actually received. Only the first `bytesRead` bytes should be converted to text; the loop must also stop when `read()` returns `-1`.
```java
//Sensor
ObjectOutputStream oos = new ObjectOutputStream(pos);

oos.writeObject(Float.valueOf(temperature));
oos.flush();
//Actuator
ObjectInputStream ois = new ObjectInputStream(pis);
try {
    while (true) {
        Float temperature = (Float) ois.readObject();

        if (temperature < targetTemperature) {
            System.out.println("Accendere riscaldamento");
        }
    }
} catch (EOFException e) {
    // Fine comunicazione
} catch (IOException | ClassNotFoundException e) {
    e.printStackTrace();
}

```
Another valid alternative
