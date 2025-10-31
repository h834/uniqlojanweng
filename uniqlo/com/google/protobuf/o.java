package com.google.protobuf;

import com.google.protobuf.m;
import com.google.protobuf.u;
import java.util.Map;

/* compiled from: ExtensionSchemaLite.java */
/* loaded from: classes2.dex */
public final class o extends n<u.d> {

    /* compiled from: ExtensionSchemaLite.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10445a;

        static {
            int[] iArr = new int[o1.values().length];
            f10445a = iArr;
            try {
                iArr[o1.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10445a[o1.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10445a[o1.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10445a[o1.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10445a[o1.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10445a[o1.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10445a[o1.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10445a[o1.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10445a[o1.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10445a[o1.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10445a[o1.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10445a[o1.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10445a[o1.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10445a[o1.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10445a[o1.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10445a[o1.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10445a[o1.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f10445a[o1.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.protobuf.n
    public final void a(Map.Entry entry) {
        ((u.d) entry.getKey()).getClass();
    }

    @Override // com.google.protobuf.n
    public final u.e b(m mVar, n0 n0Var, int i10) {
        mVar.getClass();
        return mVar.f10441a.get(new m.a(n0Var, i10));
    }

    @Override // com.google.protobuf.n
    public final q<u.d> c(Object obj) {
        return ((u.c) obj).extensions;
    }

    @Override // com.google.protobuf.n
    public final q<u.d> d(Object obj) {
        u.c cVar = (u.c) obj;
        q<u.d> qVar = cVar.extensions;
        if (qVar.f10451b) {
            cVar.extensions = qVar.clone();
        }
        return cVar.extensions;
    }

    @Override // com.google.protobuf.n
    public final boolean e(n0 n0Var) {
        return n0Var instanceof u.c;
    }

    @Override // com.google.protobuf.n
    public final void f(Object obj) {
        ((u.c) obj).extensions.l();
    }

    @Override // com.google.protobuf.n
    public final Object g(Object obj) {
        throw null;
    }

    @Override // com.google.protobuf.n
    public final void h(Object obj) {
        throw null;
    }

    @Override // com.google.protobuf.n
    public final void i(Object obj) {
        throw null;
    }

    @Override // com.google.protobuf.n
    public final void j(Map.Entry entry) {
        ((u.d) entry.getKey()).getClass();
        int[] iArr = a.f10445a;
        throw null;
    }
}
