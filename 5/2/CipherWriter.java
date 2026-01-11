import java.io.*;

public class CipherWriter extends FilterWriter {
    private final int keyOffset;

    protected CipherWriter(Writer out, char keyChar) {
        super(out);
        this.keyOffset = (int) keyChar;
    }

    @Override
    public void write(int c) throws IOException {
        super.write(c + keyOffset);
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        for (int i = off; i < off + len; i++) {
            this.write(cbuf[i]);
        }
    }

    @Override
    public void write(String str, int off, int len) throws IOException {
        for (int i = off; i < off + len; i++) {
            this.write(str.charAt(i));
        }
    }
}