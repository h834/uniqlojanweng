package np;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* compiled from: ReadableBuffers.java */
/* loaded from: classes2.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public static final b f24971a = new b(new byte[0], 0, 0);

    /* compiled from: ReadableBuffers.java */
    /* loaded from: classes2.dex */
    public static class b extends np.b {

        /* renamed from: a, reason: collision with root package name */
        public int f24973a;

        /* renamed from: b, reason: collision with root package name */
        public final int f24974b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f24975c;

        /* renamed from: d, reason: collision with root package name */
        public int f24976d = -1;

        public b(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.n("offset must be >= 0", z10);
            if (i11 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            aj.t.n("length must be >= 0", z11);
            int i12 = i11 + i10;
            aj.t.n("offset + length exceeds array boundary", i12 <= bArr.length);
            this.f24975c = bArr;
            this.f24973a = i10;
            this.f24974b = i12;
        }

        @Override // np.j2
        public final void W(byte[] bArr, int i10, int i11) {
            System.arraycopy(this.f24975c, this.f24973a, bArr, i10, i11);
            this.f24973a += i11;
        }

        @Override // np.b, np.j2
        public final void b0() {
            this.f24976d = this.f24973a;
        }

        @Override // np.j2
        public final int c() {
            return this.f24974b - this.f24973a;
        }

        @Override // np.j2
        public final void o0(OutputStream outputStream, int i10) {
            a(i10);
            outputStream.write(this.f24975c, this.f24973a, i10);
            this.f24973a += i10;
        }

        @Override // np.j2
        public final int readUnsignedByte() {
            a(1);
            int i10 = this.f24973a;
            this.f24973a = i10 + 1;
            return this.f24975c[i10] & 255;
        }

        @Override // np.b, np.j2
        public final void reset() {
            int i10 = this.f24976d;
            if (i10 != -1) {
                this.f24973a = i10;
                return;
            }
            throw new InvalidMarkException();
        }

        @Override // np.j2
        public final void skipBytes(int i10) {
            a(i10);
            this.f24973a += i10;
        }

        @Override // np.j2
        public final j2 u(int i10) {
            a(i10);
            int i11 = this.f24973a;
            this.f24973a = i11 + i10;
            return new b(this.f24975c, i11, i10);
        }

        @Override // np.j2
        public final void z0(ByteBuffer byteBuffer) {
            aj.t.t(byteBuffer, "dest");
            int remaining = byteBuffer.remaining();
            a(remaining);
            byteBuffer.put(this.f24975c, this.f24973a, remaining);
            this.f24973a += remaining;
        }
    }

    /* compiled from: ReadableBuffers.java */
    /* loaded from: classes2.dex */
    public static final class a extends InputStream implements mp.c0 {

        /* renamed from: a, reason: collision with root package name */
        public final j2 f24972a;

        public a(j2 j2Var) {
            aj.t.t(j2Var, "buffer");
            this.f24972a = j2Var;
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.f24972a.c();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f24972a.close();
        }

        @Override // java.io.InputStream
        public final void mark(int i10) {
            this.f24972a.b0();
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return this.f24972a.markSupported();
        }

        @Override // java.io.InputStream
        public final int read() {
            j2 j2Var = this.f24972a;
            if (j2Var.c() == 0) {
                return -1;
            }
            return j2Var.readUnsignedByte();
        }

        @Override // java.io.InputStream
        public final void reset() {
            this.f24972a.reset();
        }

        @Override // java.io.InputStream
        public final long skip(long j10) {
            j2 j2Var = this.f24972a;
            int min = (int) Math.min(j2Var.c(), j10);
            j2Var.skipBytes(min);
            return min;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) {
            j2 j2Var = this.f24972a;
            if (j2Var.c() == 0) {
                return -1;
            }
            int min = Math.min(j2Var.c(), i11);
            j2Var.W(bArr, i10, min);
            return min;
        }
    }
}
