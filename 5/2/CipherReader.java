import java.io.*;

public class CipherReader extends FilterReader {
    private final int keyOffset;

    public CipherReader(java.io.Reader in, char keyChar) {
        super(in);
        this.keyOffset = (int) keyChar;
    }

    @Override
    public int read() throws IOException {
        int c = super.read();
        return c == -1 ? -1 : c - keyOffset;
    }

    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        int count = super.read(cbuf, off, len);
        for (int i = off; i < off + count; i++) {
            cbuf[i] -= keyOffset;
        }
        return count;
    }
}