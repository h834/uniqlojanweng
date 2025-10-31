package op;

import java.io.EOFException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import mt.y;
import mt.z;
import np.j2;

/* compiled from: OkHttpReadableBuffer.java */
/* loaded from: classes2.dex */
public final class m extends np.b {

    /* renamed from: a, reason: collision with root package name */
    public final mt.g f26877a;

    public m(mt.g gVar) {
        this.f26877a = gVar;
    }

    @Override // np.j2
    public final void W(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            int read = this.f26877a.read(bArr, i10, i11);
            if (read != -1) {
                i11 -= read;
                i10 += read;
            } else {
                throw new IndexOutOfBoundsException(androidx.activity.b.c("EOF trying to read ", i11, " bytes"));
            }
        }
    }

    @Override // np.j2
    public final int c() {
        return (int) this.f26877a.f23741b;
    }

    @Override // np.b, np.j2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26877a.M();
    }

    @Override // np.j2
    public final void o0(OutputStream out, int i10) {
        long j10 = i10;
        mt.g gVar = this.f26877a;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(out, "out");
        mt.b.b(gVar.f23741b, 0L, j10);
        y yVar = gVar.f23740a;
        while (j10 > 0) {
            Intrinsics.c(yVar);
            int min = (int) Math.min(j10, yVar.f23778c - yVar.f23777b);
            out.write(yVar.f23776a, yVar.f23777b, min);
            int i11 = yVar.f23777b + min;
            yVar.f23777b = i11;
            long j11 = min;
            gVar.f23741b -= j11;
            j10 -= j11;
            if (i11 == yVar.f23778c) {
                y a10 = yVar.a();
                gVar.f23740a = a10;
                z.a(yVar);
                yVar = a10;
            }
        }
    }

    @Override // np.j2
    public final int readUnsignedByte() {
        try {
            return this.f26877a.readByte() & 255;
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // np.j2
    public final void skipBytes(int i10) {
        try {
            this.f26877a.skip(i10);
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // np.j2
    public final j2 u(int i10) {
        mt.g gVar = new mt.g();
        gVar.A(this.f26877a, i10);
        return new m(gVar);
    }

    @Override // np.j2
    public final void z0(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }
}
