Receiver
 PipedInputStream pip;

Sender
PipedOutputStream pos;

Communication methods
Buffered:
- BufferedWriter(pos) - BufferedReader(pip)
  String msg="..(messagge/format)"+var -
  bw.write(msg) - br = new BufferedReader(new InputStreamReader(pip))
  bw.newLie();  - String msg= br.readLine()
  bw.flush();
- Datastream
DataInputStream dis= new DataInputStream(pis);
   float temp=dis.readFloat();
     DataOutputStream dos=new DataOutputStream(pos);
      dos.writeFloat(temp);
                        dos.flush();

-ObjectStream
          ObjectOutputStream oos = null;
          oos = new ObjectOutputStream(pos);
           Message tempMessage = new Message(temperature);
                try {
                    oos.writeObject(tempMessage);
                    oos.flush();
                } catch(IOException e) {}    
          Reading the message  
            byte buffer[] = new byte[128];
diff.method
int nread = 0;
while((nread = pis.read(buffer)) > 0) {
				// utilizziamo solo i primi nread byte per ricostruire la stringa,
				// ovvero i byte effettivamente ricevuti tramite pis.read(...)
                String received = new String(buffer, 0, nread, Charset.forName("UTF-8"));
                //System.out.println("Received from Sensor: " + received);
                float temperature = Float.parseFloat(received);
         trad method
          try (ObjectInputStream ois = new ObjectInputStream(pis)) {
                Object obj = ois.readObject();
                System.out.println("Letto dallo stream: " + obj);
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
