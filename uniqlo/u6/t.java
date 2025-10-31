package u6;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RecyclableBufferedInputStream.java */
/* loaded from: classes.dex */
public final class t extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    public volatile byte[] f32213a;

    /* renamed from: b, reason: collision with root package name */
    public int f32214b;

    /* renamed from: c, reason: collision with root package name */
    public int f32215c;

    /* renamed from: d, reason: collision with root package name */
    public int f32216d;

    /* renamed from: e, reason: collision with root package name */
    public int f32217e;

    /* renamed from: f, reason: collision with root package name */
    public final o6.b f32218f;

    /* compiled from: RecyclableBufferedInputStream.java */
    /* loaded from: classes.dex */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public t(@NonNull InputStream inputStream, @NonNull o6.b bVar) {
        super(inputStream);
        this.f32216d = -1;
        this.f32218f = bVar;
        this.f32213a = (byte[]) bVar.c(65536, byte[].class);
    }

    public static void C() {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) {
        int i10 = this.f32216d;
        if (i10 != -1) {
            int i11 = this.f32217e - i10;
            int i12 = this.f32215c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f32214b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f32218f.c(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f32213a = bArr2;
                    this.f32218f.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f32217e - this.f32216d;
                this.f32217e = i13;
                this.f32216d = 0;
                this.f32214b = 0;
                int read = inputStream.read(bArr, i13, bArr.length - i13);
                int i14 = this.f32217e;
                if (read > 0) {
                    i14 += read;
                }
                this.f32214b = i14;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f32216d = -1;
            this.f32217e = 0;
            this.f32214b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f32213a != null && inputStream != null) {
        } else {
            C();
            throw null;
        }
        return (this.f32214b - this.f32217e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f32213a != null) {
            this.f32218f.put(this.f32213a);
            this.f32213a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final synchronized void h() {
        if (this.f32213a != null) {
            this.f32218f.put(this.f32213a);
            this.f32213a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
        this.f32215c = Math.max(this.f32215c, i10);
        this.f32216d = this.f32217e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f32213a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f32217e >= this.f32214b && a(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.f32213a && (bArr = this.f32213a) == null) {
                C();
                throw null;
            }
            int i10 = this.f32214b;
            int i11 = this.f32217e;
            if (i10 - i11 <= 0) {
                return -1;
            }
            this.f32217e = i11 + 1;
            return bArr[i11] & 255;
        }
        C();
        throw null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f32213a != null) {
            int i10 = this.f32216d;
            if (-1 != i10) {
                this.f32217e = i10;
            } else {
                throw new a("Mark has been invalidated, pos: " + this.f32217e + " markLimit: " + this.f32215c);
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f32213a;
        if (bArr != null) {
            InputStream inputStream = ((FilterInputStream) this).in;
            if (inputStream != null) {
                int i10 = this.f32214b;
                int i11 = this.f32217e;
                if (i10 - i11 >= j10) {
                    this.f32217e = (int) (i11 + j10);
                    return j10;
                }
                long j11 = i10 - i11;
                this.f32217e = i10;
                if (this.f32216d != -1 && j10 <= this.f32215c) {
                    if (a(inputStream, bArr) == -1) {
                        return j11;
                    }
                    int i12 = this.f32214b;
                    int i13 = this.f32217e;
                    if (i12 - i13 >= j10 - j11) {
                        this.f32217e = (int) ((i13 + j10) - j11);
                        return j10;
                    }
                    long j12 = (j11 + i12) - i13;
                    this.f32217e = i12;
                    return j12;
                }
                return j11 + inputStream.skip(j10 - j11);
            }
            C();
            throw null;
        }
        C();
        throw null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(@NonNull byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.f32213a;
        if (bArr2 == null) {
            C();
            throw null;
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f32217e;
            int i15 = this.f32214b;
            if (i14 < i15) {
                int i16 = i15 - i14;
                if (i16 >= i11) {
                    i16 = i11;
                }
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f32217e += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f32216d == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f32213a && (bArr2 = this.f32213a) == null) {
                        C();
                        throw null;
                    }
                    int i17 = this.f32214b;
                    int i18 = this.f32217e;
                    i13 = i17 - i18;
                    if (i13 >= i12) {
                        i13 = i12;
                    }
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f32217e += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            C();
            throw null;
        }
    }
}
