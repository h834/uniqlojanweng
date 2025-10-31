package com.google.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;

/* compiled from: UnknownFieldSchema.java */
/* loaded from: classes2.dex */
public abstract class h1<T, B> {
    public abstract void a(B b9, int i10, int i11);

    public abstract void b(B b9, int i10, long j10);

    public abstract void c(int i10, Object obj, Object obj2);

    public abstract void d(B b9, int i10, g gVar);

    public abstract void e(B b9, int i10, long j10);

    public abstract i1 f(Object obj);

    public abstract i1 g(Object obj);

    public abstract int h(T t7);

    public abstract int i(T t7);

    public abstract void j(Object obj);

    public abstract i1 k(Object obj, Object obj2);

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l(int i10, b1 b1Var, Object obj) {
        i iVar = (i) b1Var;
        int i11 = iVar.f10412b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 != 0) {
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        if (i13 == 4) {
                            return false;
                        }
                        if (i13 == 5) {
                            iVar.w(5);
                            a(obj, i12, iVar.f10411a.k());
                            return true;
                        }
                        int i14 = InvalidProtocolBufferException.f10326c;
                        throw new InvalidProtocolBufferException.InvalidWireTypeException();
                    }
                    i1 m4 = m();
                    int i15 = (i12 << 3) | 4;
                    int i16 = i10 + 1;
                    if (i16 >= 100) {
                        throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    while (iVar.a() != Integer.MAX_VALUE && l(i16, iVar, m4)) {
                    }
                    if (i15 == iVar.f10412b) {
                        c(i12, obj, q(m4));
                        return true;
                    }
                    throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
                }
                d(obj, i12, iVar.e());
                return true;
            }
            iVar.w(1);
            b(obj, i12, iVar.f10411a.l());
            return true;
        }
        iVar.w(0);
        e(obj, i12, iVar.f10411a.o());
        return true;
    }

    public abstract i1 m();

    public abstract void n(Object obj, B b9);

    public abstract void o(Object obj, T t7);

    public abstract void p();

    public abstract i1 q(Object obj);

    public abstract void r(Object obj, j jVar);

    public abstract void s(Object obj, j jVar);
}
