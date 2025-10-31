package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.h0;
import com.google.android.gms.common.api.a;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* compiled from: CodedInputStreamReader.java */
/* loaded from: classes.dex */
public final class j implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final i f3163a;

    /* renamed from: b, reason: collision with root package name */
    public int f3164b;

    /* renamed from: c, reason: collision with root package name */
    public int f3165c;

    /* renamed from: d, reason: collision with root package name */
    public int f3166d = 0;

    /* compiled from: CodedInputStreamReader.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3167a;

        static {
            int[] iArr = new int[p1.values().length];
            f3167a = iArr;
            try {
                iArr[p1.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3167a[p1.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3167a[p1.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3167a[p1.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3167a[p1.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3167a[p1.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3167a[p1.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3167a[p1.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3167a[p1.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3167a[p1.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3167a[p1.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3167a[p1.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3167a[p1.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3167a[p1.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3167a[p1.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3167a[p1.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3167a[p1.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public j(i iVar) {
        Charset charset = y.f3241a;
        if (iVar != null) {
            this.f3163a = iVar;
            iVar.f3147d = this;
            return;
        }
        throw new NullPointerException("input");
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void A(List<String> list) {
        R(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final h B() {
        T(2);
        return this.f3163a.g();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void C(List<Float> list) {
        int u;
        int u10;
        boolean z10 = list instanceof u;
        i iVar = this.f3163a;
        if (z10) {
            u uVar = (u) list;
            int i10 = this.f3164b & 7;
            if (i10 != 2) {
                if (i10 != 5) {
                    throw InvalidProtocolBufferException.b();
                }
                do {
                    uVar.h(iVar.l());
                    if (iVar.c()) {
                        return;
                    } else {
                        u10 = iVar.u();
                    }
                } while (u10 == this.f3164b);
                this.f3166d = u10;
                return;
            }
            int v4 = iVar.v();
            U(v4);
            int b9 = iVar.b() + v4;
            do {
                uVar.h(iVar.l());
            } while (iVar.b() < b9);
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 2) {
            if (i11 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Float.valueOf(iVar.l()));
                if (iVar.c()) {
                    return;
                } else {
                    u = iVar.u();
                }
            } while (u == this.f3164b);
            this.f3166d = u;
            return;
        }
        int v10 = iVar.v();
        U(v10);
        int b10 = iVar.b() + v10;
        do {
            list.add(Float.valueOf(iVar.l()));
        } while (iVar.b() < b10);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int D() {
        T(0);
        return this.f3163a.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.c1
    public final <T> void E(List<T> list, d1<T> d1Var, o oVar) {
        int u;
        int i10 = this.f3164b;
        if ((i10 & 7) != 3) {
            int i11 = InvalidProtocolBufferException.f3077a;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(P(d1Var, oVar));
            i iVar = this.f3163a;
            if (!iVar.c() && this.f3166d == 0) {
                u = iVar.u();
            } else {
                return;
            }
        } while (u == i10);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final boolean F() {
        int i10;
        i iVar = this.f3163a;
        if (!iVar.c() && (i10 = this.f3164b) != this.f3165c) {
            return iVar.x(i10);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int G() {
        T(5);
        return this.f3163a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void H(List<h> list) {
        int u;
        if ((this.f3164b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(B());
            i iVar = this.f3163a;
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void I(List<Double> list) {
        int u;
        int u10;
        boolean z10 = list instanceof l;
        i iVar = this.f3163a;
        if (z10) {
            l lVar = (l) list;
            int i10 = this.f3164b & 7;
            if (i10 != 1) {
                if (i10 == 2) {
                    int v4 = iVar.v();
                    V(v4);
                    int b9 = iVar.b() + v4;
                    do {
                        lVar.h(iVar.h());
                    } while (iVar.b() < b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                lVar.h(iVar.h());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 1) {
            if (i11 == 2) {
                int v10 = iVar.v();
                V(v10);
                int b10 = iVar.b() + v10;
                do {
                    list.add(Double.valueOf(iVar.h()));
                } while (iVar.b() < b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Double.valueOf(iVar.h()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.c1
    public final <T> void J(List<T> list, d1<T> d1Var, o oVar) {
        int u;
        int i10 = this.f3164b;
        if ((i10 & 7) != 2) {
            int i11 = InvalidProtocolBufferException.f3077a;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(Q(d1Var, oVar));
            i iVar = this.f3163a;
            if (!iVar.c() && this.f3166d == 0) {
                u = iVar.u();
            } else {
                return;
            }
        } while (u == i10);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final long K() {
        T(0);
        return this.f3163a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final String L() {
        T(2);
        return this.f3163a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void M(List<Long> list) {
        int u;
        int u10;
        boolean z10 = list instanceof f0;
        i iVar = this.f3163a;
        if (z10) {
            f0 f0Var = (f0) list;
            int i10 = this.f3164b & 7;
            if (i10 != 1) {
                if (i10 == 2) {
                    int v4 = iVar.v();
                    V(v4);
                    int b9 = iVar.b() + v4;
                    do {
                        f0Var.h(iVar.k());
                    } while (iVar.b() < b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                f0Var.h(iVar.k());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 1) {
            if (i11 == 2) {
                int v10 = iVar.v();
                V(v10);
                int b10 = iVar.b() + v10;
                do {
                    list.add(Long.valueOf(iVar.k()));
                } while (iVar.b() < b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(iVar.k()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final <T> T N(d1<T> d1Var, o oVar) {
        T(3);
        return (T) P(d1Var, oVar);
    }

    public final Object O(p1 p1Var, Class<?> cls, o oVar) {
        switch (a.f3167a[p1Var.ordinal()]) {
            case 1:
                return Boolean.valueOf(j());
            case 2:
                return B();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(s());
            case 5:
                return Integer.valueOf(i());
            case 6:
                return Long.valueOf(e());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(D());
            case 9:
                return Long.valueOf(K());
            case 10:
                T(2);
                return Q(z0.f3243c.a(cls), oVar);
            case 11:
                return Integer.valueOf(G());
            case 12:
                return Long.valueOf(k());
            case 13:
                return Integer.valueOf(u());
            case 14:
                return Long.valueOf(v());
            case 15:
                return L();
            case 16:
                return Integer.valueOf(m());
            case 17:
                return Long.valueOf(d());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    public final <T> T P(d1<T> d1Var, o oVar) {
        int i10 = this.f3165c;
        this.f3165c = ((this.f3164b >>> 3) << 3) | 4;
        try {
            T newInstance = d1Var.newInstance();
            d1Var.g(newInstance, this, oVar);
            d1Var.b(newInstance);
            if (this.f3164b == this.f3165c) {
                return newInstance;
            }
            throw InvalidProtocolBufferException.e();
        } finally {
            this.f3165c = i10;
        }
    }

    public final <T> T Q(d1<T> d1Var, o oVar) {
        i iVar = this.f3163a;
        int v4 = iVar.v();
        if (iVar.f3144a < iVar.f3145b) {
            int e10 = iVar.e(v4);
            T newInstance = d1Var.newInstance();
            iVar.f3144a++;
            d1Var.g(newInstance, this, oVar);
            d1Var.b(newInstance);
            iVar.a(0);
            iVar.f3144a--;
            iVar.d(e10);
            return newInstance;
        }
        throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public final void R(List<String> list, boolean z10) {
        String x10;
        int u;
        int u10;
        if ((this.f3164b & 7) == 2) {
            boolean z11 = list instanceof d0;
            i iVar = this.f3163a;
            if (z11 && !z10) {
                d0 d0Var = (d0) list;
                do {
                    d0Var.s(B());
                    if (iVar.c()) {
                        return;
                    } else {
                        u10 = iVar.u();
                    }
                } while (u10 == this.f3164b);
                this.f3166d = u10;
                return;
            }
            do {
                if (z10) {
                    x10 = L();
                } else {
                    x10 = x();
                }
                list.add(x10);
                if (iVar.c()) {
                    return;
                } else {
                    u = iVar.u();
                }
            } while (u == this.f3164b);
            this.f3166d = u;
            return;
        }
        throw InvalidProtocolBufferException.b();
    }

    public final void S(int i10) {
        if (this.f3163a.b() == i10) {
        } else {
            throw InvalidProtocolBufferException.f();
        }
    }

    public final void T(int i10) {
        if ((this.f3164b & 7) == i10) {
        } else {
            throw InvalidProtocolBufferException.b();
        }
    }

    public final void U(int i10) {
        if ((i10 & 3) == 0) {
        } else {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void V(int i10) {
        if ((i10 & 7) == 0) {
        } else {
            throw InvalidProtocolBufferException.e();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int a() {
        return this.f3164b;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final <T> T b(d1<T> d1Var, o oVar) {
        T(2);
        return (T) Q(d1Var, oVar);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void c(List<Integer> list) {
        int u;
        int u10;
        boolean z10 = list instanceof x;
        i iVar = this.f3163a;
        if (z10) {
            x xVar = (x) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        xVar.h(iVar.q());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                xVar.h(iVar.q());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Integer.valueOf(iVar.q()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(iVar.q()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final long d() {
        T(0);
        return this.f3163a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final long e() {
        T(1);
        return this.f3163a.k();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void f(List<Integer> list) {
        int u;
        int u10;
        boolean z10 = list instanceof x;
        i iVar = this.f3163a;
        if (z10) {
            x xVar = (x) list;
            int i10 = this.f3164b & 7;
            if (i10 != 2) {
                if (i10 != 5) {
                    throw InvalidProtocolBufferException.b();
                }
                do {
                    xVar.h(iVar.o());
                    if (iVar.c()) {
                        return;
                    } else {
                        u10 = iVar.u();
                    }
                } while (u10 == this.f3164b);
                this.f3166d = u10;
                return;
            }
            int v4 = iVar.v();
            U(v4);
            int b9 = iVar.b() + v4;
            do {
                xVar.h(iVar.o());
            } while (iVar.b() < b9);
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 2) {
            if (i11 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Integer.valueOf(iVar.o()));
                if (iVar.c()) {
                    return;
                } else {
                    u = iVar.u();
                }
            } while (u == this.f3164b);
            this.f3166d = u;
            return;
        }
        int v10 = iVar.v();
        U(v10);
        int b10 = iVar.b() + v10;
        do {
            list.add(Integer.valueOf(iVar.o()));
        } while (iVar.b() < b10);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void g(List<Long> list) {
        int u;
        int u10;
        boolean z10 = list instanceof f0;
        i iVar = this.f3163a;
        if (z10) {
            f0 f0Var = (f0) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        f0Var.h(iVar.r());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                f0Var.h(iVar.r());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Long.valueOf(iVar.r()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(iVar.r()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void h(List<Integer> list) {
        int u;
        int u10;
        boolean z10 = list instanceof x;
        i iVar = this.f3163a;
        if (z10) {
            x xVar = (x) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        xVar.h(iVar.v());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                xVar.h(iVar.v());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Integer.valueOf(iVar.v()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(iVar.v()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int i() {
        T(5);
        return this.f3163a.j();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final boolean j() {
        T(0);
        return this.f3163a.f();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final long k() {
        T(1);
        return this.f3163a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void l(List<Long> list) {
        int u;
        int u10;
        boolean z10 = list instanceof f0;
        i iVar = this.f3163a;
        if (z10) {
            f0 f0Var = (f0) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        f0Var.h(iVar.w());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                f0Var.h(iVar.w());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Long.valueOf(iVar.w()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(iVar.w()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int m() {
        T(0);
        return this.f3163a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void n(List<Long> list) {
        int u;
        int u10;
        boolean z10 = list instanceof f0;
        i iVar = this.f3163a;
        if (z10) {
            f0 f0Var = (f0) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        f0Var.h(iVar.n());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                f0Var.h(iVar.n());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Long.valueOf(iVar.n()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(iVar.n()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void o(List<Long> list) {
        int u;
        int u10;
        boolean z10 = list instanceof f0;
        i iVar = this.f3163a;
        if (z10) {
            f0 f0Var = (f0) list;
            int i10 = this.f3164b & 7;
            if (i10 != 1) {
                if (i10 == 2) {
                    int v4 = iVar.v();
                    V(v4);
                    int b9 = iVar.b() + v4;
                    do {
                        f0Var.h(iVar.p());
                    } while (iVar.b() < b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                f0Var.h(iVar.p());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 1) {
            if (i11 == 2) {
                int v10 = iVar.v();
                V(v10);
                int b10 = iVar.b() + v10;
                do {
                    list.add(Long.valueOf(iVar.p()));
                } while (iVar.b() < b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(iVar.p()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void p(List<Integer> list) {
        int u;
        int u10;
        boolean z10 = list instanceof x;
        i iVar = this.f3163a;
        if (z10) {
            x xVar = (x) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        xVar.h(iVar.m());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                xVar.h(iVar.m());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Integer.valueOf(iVar.m()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(iVar.m()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void q(List<Integer> list) {
        int u;
        int u10;
        boolean z10 = list instanceof x;
        i iVar = this.f3163a;
        if (z10) {
            x xVar = (x) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        xVar.h(iVar.i());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                xVar.h(iVar.i());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Integer.valueOf(iVar.i()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(iVar.i()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        r10.put(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005d, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <K, V> void r(Map<K, V> map, h0.a<K, V> aVar, o oVar) {
        T(2);
        i iVar = this.f3163a;
        int e10 = iVar.e(iVar.v());
        Object obj = aVar.f3141b;
        V v4 = aVar.f3143d;
        Object obj2 = v4;
        while (true) {
            try {
                int y10 = y();
                if (y10 == Integer.MAX_VALUE || iVar.c()) {
                    break;
                }
                if (y10 != 1) {
                    if (y10 != 2) {
                        try {
                            if (!F()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                                break;
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!F()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        obj2 = O(aVar.f3142c, v4.getClass(), oVar);
                    }
                } else {
                    obj = O(aVar.f3140a, null, null);
                }
            } finally {
                iVar.d(e10);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final double readDouble() {
        T(1);
        return this.f3163a.h();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final float readFloat() {
        T(5);
        return this.f3163a.l();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int s() {
        T(0);
        return this.f3163a.i();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void t(List<Integer> list) {
        int u;
        int u10;
        boolean z10 = list instanceof x;
        i iVar = this.f3163a;
        if (z10) {
            x xVar = (x) list;
            int i10 = this.f3164b & 7;
            if (i10 != 2) {
                if (i10 != 5) {
                    throw InvalidProtocolBufferException.b();
                }
                do {
                    xVar.h(iVar.j());
                    if (iVar.c()) {
                        return;
                    } else {
                        u10 = iVar.u();
                    }
                } while (u10 == this.f3164b);
                this.f3166d = u10;
                return;
            }
            int v4 = iVar.v();
            U(v4);
            int b9 = iVar.b() + v4;
            do {
                xVar.h(iVar.j());
            } while (iVar.b() < b9);
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 2) {
            if (i11 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            do {
                list.add(Integer.valueOf(iVar.j()));
                if (iVar.c()) {
                    return;
                } else {
                    u = iVar.u();
                }
            } while (u == this.f3164b);
            this.f3166d = u;
            return;
        }
        int v10 = iVar.v();
        U(v10);
        int b10 = iVar.b() + v10;
        do {
            list.add(Integer.valueOf(iVar.j()));
        } while (iVar.b() < b10);
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int u() {
        T(0);
        return this.f3163a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final long v() {
        T(0);
        return this.f3163a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void w(List<Boolean> list) {
        int u;
        int u10;
        boolean z10 = list instanceof e;
        i iVar = this.f3163a;
        if (z10) {
            e eVar = (e) list;
            int i10 = this.f3164b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = iVar.b() + iVar.v();
                    do {
                        eVar.h(iVar.f());
                    } while (iVar.b() < b9);
                    S(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                eVar.h(iVar.f());
                if (iVar.c()) {
                    return;
                } else {
                    u10 = iVar.u();
                }
            } while (u10 == this.f3164b);
            this.f3166d = u10;
            return;
        }
        int i11 = this.f3164b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = iVar.b() + iVar.v();
                do {
                    list.add(Boolean.valueOf(iVar.f()));
                } while (iVar.b() < b10);
                S(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Boolean.valueOf(iVar.f()));
            if (iVar.c()) {
                return;
            } else {
                u = iVar.u();
            }
        } while (u == this.f3164b);
        this.f3166d = u;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final String x() {
        T(2);
        return this.f3163a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final int y() {
        int i10 = this.f3166d;
        if (i10 != 0) {
            this.f3164b = i10;
            this.f3166d = 0;
        } else {
            this.f3164b = this.f3163a.u();
        }
        int i11 = this.f3164b;
        if (i11 != 0 && i11 != this.f3165c) {
            return i11 >>> 3;
        }
        return a.e.API_PRIORITY_OTHER;
    }

    @Override // androidx.datastore.preferences.protobuf.c1
    public final void z(List<String> list) {
        R(list, false);
    }
}
