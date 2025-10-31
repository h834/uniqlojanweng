package np;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: CompositeReadableBuffer.java */
/* loaded from: classes2.dex */
public final class w extends np.b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f25330e = new a();

    /* renamed from: f, reason: collision with root package name */
    public static final b f25331f = new b();

    /* renamed from: i, reason: collision with root package name */
    public static final c f25332i = new c();

    /* renamed from: p, reason: collision with root package name */
    public static final d f25333p = new d();

    /* renamed from: q, reason: collision with root package name */
    public static final e f25334q = new e();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f25335a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f25336b;

    /* renamed from: c, reason: collision with root package name */
    public int f25337c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f25338d;

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public class a implements f<Void> {
        @Override // np.w.g
        public final int a(j2 j2Var, int i10, Object obj, int i11) {
            return j2Var.readUnsignedByte();
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public class b implements f<Void> {
        @Override // np.w.g
        public final int a(j2 j2Var, int i10, Object obj, int i11) {
            j2Var.skipBytes(i10);
            return 0;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public class c implements f<byte[]> {
        @Override // np.w.g
        public final int a(j2 j2Var, int i10, Object obj, int i11) {
            j2Var.W((byte[]) obj, i11, i10);
            return i11 + i10;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public class d implements f<ByteBuffer> {
        @Override // np.w.g
        public final int a(j2 j2Var, int i10, Object obj, int i11) {
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            int limit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + i10);
            j2Var.z0(byteBuffer);
            byteBuffer.limit(limit);
            return 0;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public class e implements g<OutputStream> {
        @Override // np.w.g
        public final int a(j2 j2Var, int i10, OutputStream outputStream, int i11) {
            j2Var.o0(outputStream, i10);
            return 0;
        }
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public interface f<T> extends g<T> {
    }

    /* compiled from: CompositeReadableBuffer.java */
    /* loaded from: classes2.dex */
    public interface g<T> {
        int a(j2 j2Var, int i10, T t7, int i11);
    }

    public w(int i10) {
        new ArrayDeque(2);
        this.f25335a = new ArrayDeque(i10);
    }

    public final void C() {
        boolean z10 = this.f25338d;
        ArrayDeque arrayDeque = this.f25335a;
        if (z10) {
            this.f25336b.add((j2) arrayDeque.remove());
            j2 j2Var = (j2) arrayDeque.peek();
            if (j2Var != null) {
                j2Var.b0();
                return;
            }
            return;
        }
        ((j2) arrayDeque.remove()).close();
    }

    public final <T> int M(g<T> gVar, int i10, T t7, int i11) {
        a(i10);
        ArrayDeque arrayDeque = this.f25335a;
        if (!arrayDeque.isEmpty() && ((j2) arrayDeque.peek()).c() == 0) {
            C();
        }
        while (i10 > 0 && !arrayDeque.isEmpty()) {
            j2 j2Var = (j2) arrayDeque.peek();
            int min = Math.min(i10, j2Var.c());
            i11 = gVar.a(j2Var, min, t7, i11);
            i10 -= min;
            this.f25337c -= min;
            if (((j2) arrayDeque.peek()).c() == 0) {
                C();
            }
        }
        if (i10 <= 0) {
            return i11;
        }
        throw new AssertionError("Failed executing read operation");
    }

    @Override // np.j2
    public final void W(byte[] bArr, int i10, int i11) {
        d0(f25332i, i11, bArr, i10);
    }

    @Override // np.b, np.j2
    public final void b0() {
        ArrayDeque arrayDeque = this.f25336b;
        ArrayDeque arrayDeque2 = this.f25335a;
        if (arrayDeque == null) {
            this.f25336b = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f25336b.isEmpty()) {
            ((j2) this.f25336b.remove()).close();
        }
        this.f25338d = true;
        j2 j2Var = (j2) arrayDeque2.peek();
        if (j2Var != null) {
            j2Var.b0();
        }
    }

    @Override // np.j2
    public final int c() {
        return this.f25337c;
    }

    @Override // np.b, np.j2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (true) {
            ArrayDeque arrayDeque = this.f25335a;
            if (arrayDeque.isEmpty()) {
                break;
            } else {
                ((j2) arrayDeque.remove()).close();
            }
        }
        if (this.f25336b != null) {
            while (!this.f25336b.isEmpty()) {
                ((j2) this.f25336b.remove()).close();
            }
        }
    }

    public final <T> int d0(f<T> fVar, int i10, T t7, int i11) {
        try {
            return M(fVar, i10, t7, i11);
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void h(j2 j2Var) {
        boolean z10;
        boolean z11 = this.f25338d;
        ArrayDeque arrayDeque = this.f25335a;
        if (z11 && arrayDeque.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!(j2Var instanceof w)) {
            arrayDeque.add(j2Var);
            this.f25337c = j2Var.c() + this.f25337c;
        } else {
            w wVar = (w) j2Var;
            while (!wVar.f25335a.isEmpty()) {
                arrayDeque.add((j2) wVar.f25335a.remove());
            }
            this.f25337c += wVar.f25337c;
            wVar.f25337c = 0;
            wVar.close();
        }
        if (z10) {
            ((j2) arrayDeque.peek()).b0();
        }
    }

    @Override // np.b, np.j2
    public final boolean markSupported() {
        Iterator it = this.f25335a.iterator();
        while (it.hasNext()) {
            if (!((j2) it.next()).markSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // np.j2
    public final void o0(OutputStream outputStream, int i10) {
        M(f25334q, i10, outputStream, 0);
    }

    @Override // np.j2
    public final int readUnsignedByte() {
        return d0(f25330e, 1, null, 0);
    }

    @Override // np.b, np.j2
    public final void reset() {
        if (this.f25338d) {
            ArrayDeque arrayDeque = this.f25335a;
            j2 j2Var = (j2) arrayDeque.peek();
            if (j2Var != null) {
                int c10 = j2Var.c();
                j2Var.reset();
                this.f25337c = (j2Var.c() - c10) + this.f25337c;
            }
            while (true) {
                j2 j2Var2 = (j2) this.f25336b.pollLast();
                if (j2Var2 != null) {
                    j2Var2.reset();
                    arrayDeque.addFirst(j2Var2);
                    this.f25337c = j2Var2.c() + this.f25337c;
                } else {
                    return;
                }
            }
        } else {
            throw new InvalidMarkException();
        }
    }

    @Override // np.j2
    public final void skipBytes(int i10) {
        d0(f25331f, i10, null, 0);
    }

    @Override // np.j2
    public final j2 u(int i10) {
        j2 j2Var;
        int i11;
        j2 j2Var2;
        if (i10 <= 0) {
            return k2.f24971a;
        }
        a(i10);
        this.f25337c -= i10;
        j2 j2Var3 = null;
        w wVar = null;
        while (true) {
            ArrayDeque arrayDeque = this.f25335a;
            j2 j2Var4 = (j2) arrayDeque.peek();
            int c10 = j2Var4.c();
            if (c10 > i10) {
                j2Var2 = j2Var4.u(i10);
                i11 = 0;
            } else {
                if (this.f25338d) {
                    j2Var = j2Var4.u(c10);
                    C();
                } else {
                    j2Var = (j2) arrayDeque.poll();
                }
                j2 j2Var5 = j2Var;
                i11 = i10 - c10;
                j2Var2 = j2Var5;
            }
            if (j2Var3 == null) {
                j2Var3 = j2Var2;
            } else {
                if (wVar == null) {
                    int i12 = 2;
                    if (i11 != 0) {
                        i12 = Math.min(arrayDeque.size() + 2, 16);
                    }
                    wVar = new w(i12);
                    wVar.h(j2Var3);
                    j2Var3 = wVar;
                }
                wVar.h(j2Var2);
            }
            if (i11 <= 0) {
                return j2Var3;
            }
            i10 = i11;
        }
    }

    @Override // np.j2
    public final void z0(ByteBuffer byteBuffer) {
        d0(f25333p, byteBuffer.remaining(), byteBuffer, 0);
    }

    public w() {
        new ArrayDeque(2);
        this.f25335a = new ArrayDeque();
    }
}
