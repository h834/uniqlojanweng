package ze;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: QueueFile.java */
/* loaded from: classes2.dex */
public final class h implements Closeable {

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f38334i = Logger.getLogger(h.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f38335a;

    /* renamed from: b, reason: collision with root package name */
    public int f38336b;

    /* renamed from: c, reason: collision with root package name */
    public int f38337c;

    /* renamed from: d, reason: collision with root package name */
    public a f38338d;

    /* renamed from: e, reason: collision with root package name */
    public a f38339e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f38340f;

    /* compiled from: QueueFile.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final a f38341c = new a(0, 0);

        /* renamed from: a, reason: collision with root package name */
        public final int f38342a;

        /* renamed from: b, reason: collision with root package name */
        public final int f38343b;

        public a(int i10, int i11) {
            this.f38342a = i10;
            this.f38343b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.class.getSimpleName());
            sb2.append("[position = ");
            sb2.append(this.f38342a);
            sb2.append(", length = ");
            return a0.f.k(sb2, this.f38343b, "]");
        }
    }

    public h(File file) {
        byte[] bArr = new byte[16];
        this.f38340f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 4; i10 < i12; i12 = 4) {
                    int i13 = iArr[i10];
                    bArr2[i11] = (byte) (i13 >> 24);
                    bArr2[i11 + 1] = (byte) (i13 >> 16);
                    bArr2[i11 + 2] = (byte) (i13 >> 8);
                    bArr2[i11 + 3] = (byte) i13;
                    i11 += 4;
                    i10++;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f38335a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int M = M(bArr, 0);
        this.f38336b = M;
        if (M <= randomAccessFile2.length()) {
            this.f38337c = M(bArr, 4);
            int M2 = M(bArr, 8);
            int M3 = M(bArr, 12);
            this.f38338d = C(M2);
            this.f38339e = C(M3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f38336b + ", Actual length: " + randomAccessFile2.length());
    }

    public static int M(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public final a C(int i10) {
        if (i10 == 0) {
            return a.f38341c;
        }
        RandomAccessFile randomAccessFile = this.f38335a;
        randomAccessFile.seek(i10);
        return new a(i10, randomAccessFile.readInt());
    }

    public final void a(byte[] bArr) {
        boolean z10;
        int m02;
        int i10;
        int length = bArr.length;
        synchronized (this) {
            if ((length | 0) >= 0) {
                if (length <= bArr.length - 0) {
                    h(length);
                    synchronized (this) {
                        if (this.f38337c == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
        if (z10) {
            m02 = 16;
        } else {
            a aVar = this.f38339e;
            m02 = m0(aVar.f38342a + 4 + aVar.f38343b);
        }
        a aVar2 = new a(m02, length);
        byte[] bArr2 = this.f38340f;
        bArr2[0] = (byte) (length >> 24);
        bArr2[1] = (byte) (length >> 16);
        bArr2[2] = (byte) (length >> 8);
        bArr2[3] = (byte) length;
        h0(m02, bArr2, 4);
        h0(m02 + 4, bArr, length);
        if (z10) {
            i10 = m02;
        } else {
            i10 = this.f38338d.f38342a;
        }
        n0(this.f38336b, this.f38337c + 1, i10, m02);
        this.f38339e = aVar2;
        this.f38337c++;
        if (z10) {
            this.f38338d = aVar2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f38335a.close();
    }

    public final synchronized void d0() {
        int i10;
        boolean z10;
        try {
            synchronized (this) {
                i10 = this.f38337c;
                if (i10 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            return;
        } catch (Throwable th2) {
            throw th2;
        }
        if (!z10) {
            if (i10 == 1) {
                synchronized (this) {
                    n0(4096, 0, 0, 0);
                    this.f38337c = 0;
                    a aVar = a.f38341c;
                    this.f38338d = aVar;
                    this.f38339e = aVar;
                    if (this.f38336b > 4096) {
                        RandomAccessFile randomAccessFile = this.f38335a;
                        randomAccessFile.setLength(4096);
                        randomAccessFile.getChannel().force(true);
                    }
                    this.f38336b = 4096;
                }
            } else {
                a aVar2 = this.f38338d;
                int m02 = m0(aVar2.f38342a + 4 + aVar2.f38343b);
                e0(m02, this.f38340f, 0, 4);
                int M = M(this.f38340f, 0);
                n0(this.f38336b, this.f38337c - 1, m02, this.f38339e.f38342a);
                this.f38337c--;
                this.f38338d = new a(m02, M);
            }
            return;
        }
        throw new NoSuchElementException();
    }

    public final void e0(int i10, byte[] bArr, int i11, int i12) {
        int m02 = m0(i10);
        int i13 = m02 + i12;
        int i14 = this.f38336b;
        RandomAccessFile randomAccessFile = this.f38335a;
        if (i13 <= i14) {
            randomAccessFile.seek(m02);
            randomAccessFile.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - m02;
        randomAccessFile.seek(m02);
        randomAccessFile.readFully(bArr, i11, i15);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i11 + i15, i12 - i15);
    }

    public final void h(int i10) {
        int i11 = i10 + 4;
        int i02 = this.f38336b - i0();
        if (i02 >= i11) {
            return;
        }
        int i12 = this.f38336b;
        do {
            i02 += i12;
            i12 <<= 1;
        } while (i02 < i11);
        RandomAccessFile randomAccessFile = this.f38335a;
        randomAccessFile.setLength(i12);
        randomAccessFile.getChannel().force(true);
        a aVar = this.f38339e;
        int m02 = m0(aVar.f38342a + 4 + aVar.f38343b);
        if (m02 < this.f38338d.f38342a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f38336b);
            long j10 = m02 - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f38339e.f38342a;
        int i14 = this.f38338d.f38342a;
        if (i13 < i14) {
            int i15 = (this.f38336b + i13) - 16;
            n0(i12, this.f38337c, i14, i15);
            this.f38339e = new a(i15, this.f38339e.f38343b);
        } else {
            n0(i12, this.f38337c, i14, i13);
        }
        this.f38336b = i12;
    }

    public final void h0(int i10, byte[] bArr, int i11) {
        int m02 = m0(i10);
        int i12 = m02 + i11;
        int i13 = this.f38336b;
        RandomAccessFile randomAccessFile = this.f38335a;
        if (i12 <= i13) {
            randomAccessFile.seek(m02);
            randomAccessFile.write(bArr, 0, i11);
            return;
        }
        int i14 = i13 - m02;
        randomAccessFile.seek(m02);
        randomAccessFile.write(bArr, 0, i14);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, 0 + i14, i11 - i14);
    }

    public final int i0() {
        if (this.f38337c == 0) {
            return 16;
        }
        a aVar = this.f38339e;
        int i10 = aVar.f38342a;
        int i11 = this.f38338d.f38342a;
        if (i10 >= i11) {
            return (i10 - i11) + 4 + aVar.f38343b + 16;
        }
        return (((i10 + 4) + aVar.f38343b) + this.f38336b) - i11;
    }

    public final int m0(int i10) {
        int i11 = this.f38336b;
        if (i10 >= i11) {
            return (i10 + 16) - i11;
        }
        return i10;
    }

    public final void n0(int i10, int i11, int i12, int i13) {
        int i14 = 0;
        int[] iArr = {i10, i11, i12, i13};
        int i15 = 0;
        while (true) {
            byte[] bArr = this.f38340f;
            if (i14 < 4) {
                int i16 = iArr[i14];
                bArr[i15] = (byte) (i16 >> 24);
                bArr[i15 + 1] = (byte) (i16 >> 16);
                bArr[i15 + 2] = (byte) (i16 >> 8);
                bArr[i15 + 3] = (byte) i16;
                i15 += 4;
                i14++;
            } else {
                RandomAccessFile randomAccessFile = this.f38335a;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(h.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f38336b);
        sb2.append(", size=");
        sb2.append(this.f38337c);
        sb2.append(", first=");
        sb2.append(this.f38338d);
        sb2.append(", last=");
        sb2.append(this.f38339e);
        sb2.append(", element lengths=[");
        try {
            synchronized (this) {
                int i10 = this.f38338d.f38342a;
                boolean z10 = true;
                for (int i11 = 0; i11 < this.f38337c; i11++) {
                    a C = C(i10);
                    new b(C);
                    int i12 = C.f38343b;
                    if (z10) {
                        z10 = false;
                    } else {
                        sb2.append(", ");
                    }
                    sb2.append(i12);
                    i10 = m0(C.f38342a + 4 + C.f38343b);
                }
            }
        } catch (IOException e10) {
            f38334i.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    /* compiled from: QueueFile.java */
    /* loaded from: classes2.dex */
    public final class b extends InputStream {

        /* renamed from: a, reason: collision with root package name */
        public int f38344a;

        /* renamed from: b, reason: collision with root package name */
        public int f38345b;

        public b(a aVar) {
            this.f38344a = h.this.m0(aVar.f38342a + 4);
            this.f38345b = aVar.f38343b;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) {
            if (bArr != null) {
                if ((i10 | i11) >= 0 && i11 <= bArr.length - i10) {
                    int i12 = this.f38345b;
                    if (i12 <= 0) {
                        return -1;
                    }
                    if (i11 > i12) {
                        i11 = i12;
                    }
                    int i13 = this.f38344a;
                    h hVar = h.this;
                    hVar.e0(i13, bArr, i10, i11);
                    this.f38344a = hVar.m0(this.f38344a + i11);
                    this.f38345b -= i11;
                    return i11;
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            throw new NullPointerException("buffer");
        }

        @Override // java.io.InputStream
        public final int read() {
            if (this.f38345b == 0) {
                return -1;
            }
            h hVar = h.this;
            hVar.f38335a.seek(this.f38344a);
            int read = hVar.f38335a.read();
            this.f38344a = hVar.m0(this.f38344a + 1);
            this.f38345b--;
            return read;
        }
    }
}
