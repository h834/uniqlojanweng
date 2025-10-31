package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;

/* compiled from: UnknownFieldSchema.java */
/* loaded from: classes.dex */
public abstract class i1<T, B> {
    public abstract void a(B b9, int i10, int i11);

    public abstract void b(B b9, int i10, long j10);

    public abstract void c(int i10, Object obj, Object obj2);

    public abstract void d(B b9, int i10, h hVar);

    public abstract void e(B b9, int i10, long j10);

    public abstract j1 f(Object obj);

    public abstract j1 g(Object obj);

    public abstract int h(T t7);

    public abstract int i(T t7);

    public abstract void j(Object obj);

    public abstract j1 k(Object obj, Object obj2);

    public final boolean l(B b9, c1 c1Var) {
        int a10 = c1Var.a();
        int i10 = a10 >>> 3;
        int i11 = a10 & 7;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 == 5) {
                                a(b9, i10, c1Var.i());
                                return true;
                            }
                            int i12 = InvalidProtocolBufferException.f3077a;
                            throw new InvalidProtocolBufferException.InvalidWireTypeException();
                        }
                        return false;
                    }
                    j1 m4 = m();
                    int i13 = (i10 << 3) | 4;
                    while (c1Var.y() != Integer.MAX_VALUE && l(m4, c1Var)) {
                    }
                    if (i13 == c1Var.a()) {
                        c(i10, b9, q(m4));
                        return true;
                    }
                    throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
                }
                d(b9, i10, c1Var.B());
                return true;
            }
            b(b9, i10, c1Var.e());
            return true;
        }
        e(b9, i10, c1Var.K());
        return true;
    }

    public abstract j1 m();

    public abstract void n(Object obj, B b9);

    public abstract void o(Object obj, T t7);

    public abstract void p();

    public abstract j1 q(Object obj);

    public abstract void r(Object obj, k kVar);

    public abstract void s(Object obj, k kVar);
}
