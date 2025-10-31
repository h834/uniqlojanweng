package com.facebook.stetho.server;

import com.facebook.stetho.common.LogUtil;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class CompositeInputStream extends InputStream {
    private int mCurrentIndex;
    private final InputStream[] mStreams;

    public CompositeInputStream(InputStream[] inputStreamArr) {
        if (inputStreamArr != null && inputStreamArr.length >= 2) {
            this.mStreams = inputStreamArr;
            this.mCurrentIndex = 0;
            return;
        }
        throw new IllegalArgumentException("Streams must be non-null and have more than 1 entry");
    }

    private void closeAll(int i10) {
        IOException iOException = null;
        int i11 = 0;
        while (true) {
            InputStream[] inputStreamArr = this.mStreams;
            if (i11 < inputStreamArr.length) {
                try {
                    inputStreamArr[i11].close();
                } catch (IOException e10) {
                    e = e10;
                    if (i11 != i10 && iOException != null) {
                        e = iOException;
                    }
                    if (iOException != null && iOException != e) {
                        LogUtil.w(iOException, "Suppressing exception");
                    }
                    iOException = e;
                }
                i11++;
            } else {
                return;
            }
        }
    }

    private boolean tryMoveToNextStream() {
        int i10 = this.mCurrentIndex;
        if (i10 + 1 < this.mStreams.length) {
            this.mCurrentIndex = i10 + 1;
            return true;
        }
        return false;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.mStreams[this.mCurrentIndex].available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        closeAll(this.mCurrentIndex);
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        int read = read(new byte[(int) j10]);
        if (read >= 0) {
            return read;
        }
        return -1L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        int read;
        do {
            read = this.mStreams[this.mCurrentIndex].read(bArr, i10, i11);
            if (read != -1) {
                break;
            }
        } while (tryMoveToNextStream());
        return read;
    }

    @Override // java.io.InputStream
    public int read() {
        int read;
        do {
            read = this.mStreams[this.mCurrentIndex].read();
            if (read != -1) {
                break;
            }
        } while (tryMoveToNextStream());
        return read;
    }
}
