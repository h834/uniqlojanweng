package l6;

import ag.x;
import androidx.annotation.NonNull;
import com.facebook.stetho.dumpapp.Framer;
import java.io.FilterInputStream;
import java.io.InputStream;

/* compiled from: ExifOrientationStream.java */
/* loaded from: classes.dex */
public final class g extends FilterInputStream {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f22206c = {-1, -31, 0, 28, 69, Framer.EXIT_FRAME_PREFIX, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final int f22207d = 31;

    /* renamed from: a, reason: collision with root package name */
    public final byte f22208a;

    /* renamed from: b, reason: collision with root package name */
    public int f22209b;

    public g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 >= -1 && i10 <= 8) {
            this.f22208a = (byte) i10;
            return;
        }
        throw new IllegalArgumentException(x.f("Cannot add invalid orientation: ", i10));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read;
        int i10;
        int i11 = this.f22209b;
        if (i11 < 2 || i11 > (i10 = f22207d)) {
            read = super.read();
        } else if (i11 == i10) {
            read = this.f22208a;
        } else {
            read = f22206c[i11 - 2] & 255;
        }
        if (read != -1) {
            this.f22209b++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) {
        long skip = super.skip(j10);
        if (skip > 0) {
            this.f22209b = (int) (this.f22209b + skip);
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(@NonNull byte[] bArr, int i10, int i11) {
        int i12;
        int i13 = this.f22209b;
        int i14 = f22207d;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f22208a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int min = Math.min(i14 - i13, i11);
            System.arraycopy(f22206c, this.f22209b - 2, bArr, i10, min);
            i12 = min;
        }
        if (i12 > 0) {
            this.f22209b += i12;
        }
        return i12;
    }
}
