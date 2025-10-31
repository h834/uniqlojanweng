package com.google.protobuf;

import com.google.android.gms.common.api.a;
import com.google.protobuf.InvalidProtocolBufferException;
import java.nio.charset.Charset;
import java.util.List;

/* compiled from: CodedInputStreamReader.java */
/* loaded from: classes2.dex */
public final class i implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final h f10411a;

    /* renamed from: b, reason: collision with root package name */
    public int f10412b;

    /* renamed from: c, reason: collision with root package name */
    public int f10413c;

    /* renamed from: d, reason: collision with root package name */
    public int f10414d = 0;

    /* compiled from: CodedInputStreamReader.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10415a;

        static {
            int[] iArr = new int[o1.values().length];
            f10415a = iArr;
            try {
                iArr[o1.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10415a[o1.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10415a[o1.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10415a[o1.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10415a[o1.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10415a[o1.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10415a[o1.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10415a[o1.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10415a[o1.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10415a[o1.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10415a[o1.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10415a[o1.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10415a[o1.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10415a[o1.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10415a[o1.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10415a[o1.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10415a[o1.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public i(h hVar) {
        Charset charset = w.f10490a;
        if (hVar != null) {
            this.f10411a = hVar;
            hVar.f10395d = this;
            return;
        }
        throw new NullPointerException("input");
    }

    public static void y(int i10) {
        if ((i10 & 3) == 0) {
        } else {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    public static void z(int i10) {
        if ((i10 & 7) == 0) {
        } else {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
    }

    public final int a() {
        int i10 = this.f10414d;
        if (i10 != 0) {
            this.f10412b = i10;
            this.f10414d = 0;
        } else {
            this.f10412b = this.f10411a.v();
        }
        int i11 = this.f10412b;
        if (i11 != 0 && i11 != this.f10413c) {
            return i11 >>> 3;
        }
        return a.e.API_PRIORITY_OTHER;
    }

    public final <T> void b(T t7, c1<T> c1Var, m mVar) {
        int i10 = this.f10413c;
        this.f10413c = ((this.f10412b >>> 3) << 3) | 4;
        try {
            c1Var.h(t7, this, mVar);
            if (this.f10412b == this.f10413c) {
            } else {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
        } finally {
            this.f10413c = i10;
        }
    }

    public final <T> void c(T t7, c1<T> c1Var, m mVar) {
        h hVar = this.f10411a;
        int w10 = hVar.w();
        if (hVar.f10392a < hVar.f10393b) {
            int f10 = hVar.f(w10);
            hVar.f10392a++;
            c1Var.h(t7, this, mVar);
            hVar.a(0);
            hVar.f10392a--;
            hVar.e(f10);
            return;
        }
        throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void d(List<Boolean> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof e;
        h hVar = this.f10411a;
        if (z10) {
            e eVar = (e) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        eVar.h(hVar.g());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                eVar.h(hVar.g());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Boolean.valueOf(hVar.g()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Boolean.valueOf(hVar.g()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final g e() {
        w(2);
        return this.f10411a.h();
    }

    public final void f(List<g> list) {
        int v4;
        if ((this.f10412b & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(e());
            h hVar = this.f10411a;
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void g(List<Double> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof k;
        h hVar = this.f10411a;
        if (z10) {
            k kVar = (k) list;
            int i10 = this.f10412b & 7;
            if (i10 != 1) {
                if (i10 == 2) {
                    int w10 = hVar.w();
                    z(w10);
                    int b9 = hVar.b() + w10;
                    do {
                        kVar.h(hVar.i());
                    } while (hVar.b() < b9);
                    return;
                }
                int i11 = InvalidProtocolBufferException.f10326c;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                kVar.h(hVar.i());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i12 = this.f10412b & 7;
        if (i12 != 1) {
            if (i12 == 2) {
                int w11 = hVar.w();
                z(w11);
                int b10 = hVar.b() + w11;
                do {
                    list.add(Double.valueOf(hVar.i()));
                } while (hVar.b() < b10);
                return;
            }
            int i13 = InvalidProtocolBufferException.f10326c;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(Double.valueOf(hVar.i()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void h(List<Integer> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof v;
        h hVar = this.f10411a;
        if (z10) {
            v vVar = (v) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        vVar.h(hVar.j());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                vVar.h(hVar.j());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Integer.valueOf(hVar.j()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(hVar.j()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final Object i(o1 o1Var, Class<?> cls, m mVar) {
        int i10 = a.f10415a[o1Var.ordinal()];
        h hVar = this.f10411a;
        switch (i10) {
            case 1:
                w(0);
                return Boolean.valueOf(hVar.g());
            case 2:
                return e();
            case 3:
                w(1);
                return Double.valueOf(hVar.i());
            case 4:
                w(0);
                return Integer.valueOf(hVar.j());
            case 5:
                w(5);
                return Integer.valueOf(hVar.k());
            case 6:
                w(1);
                return Long.valueOf(hVar.l());
            case 7:
                w(5);
                return Float.valueOf(hVar.m());
            case 8:
                w(0);
                return Integer.valueOf(hVar.n());
            case 9:
                w(0);
                return Long.valueOf(hVar.o());
            case 10:
                w(2);
                c1 a10 = y0.f10492c.a(cls);
                Object newInstance = a10.newInstance();
                c(newInstance, a10, mVar);
                a10.b(newInstance);
                return newInstance;
            case 11:
                w(5);
                return Integer.valueOf(hVar.p());
            case 12:
                w(1);
                return Long.valueOf(hVar.q());
            case 13:
                w(0);
                return Integer.valueOf(hVar.r());
            case 14:
                w(0);
                return Long.valueOf(hVar.s());
            case 15:
                w(2);
                return hVar.u();
            case 16:
                w(0);
                return Integer.valueOf(hVar.w());
            case 17:
                w(0);
                return Long.valueOf(hVar.x());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void j(List<Integer> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof v;
        h hVar = this.f10411a;
        if (z10) {
            v vVar = (v) list;
            int i10 = this.f10412b & 7;
            if (i10 != 2) {
                if (i10 != 5) {
                    int i11 = InvalidProtocolBufferException.f10326c;
                    throw new InvalidProtocolBufferException.InvalidWireTypeException();
                }
                do {
                    vVar.h(hVar.k());
                    if (hVar.c()) {
                        return;
                    } else {
                        v10 = hVar.v();
                    }
                } while (v10 == this.f10412b);
                this.f10414d = v10;
                return;
            }
            int w10 = hVar.w();
            y(w10);
            int b9 = hVar.b() + w10;
            do {
                vVar.h(hVar.k());
            } while (hVar.b() < b9);
            return;
        }
        int i12 = this.f10412b & 7;
        if (i12 != 2) {
            if (i12 != 5) {
                int i13 = InvalidProtocolBufferException.f10326c;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                list.add(Integer.valueOf(hVar.k()));
                if (hVar.c()) {
                    return;
                } else {
                    v4 = hVar.v();
                }
            } while (v4 == this.f10412b);
            this.f10414d = v4;
            return;
        }
        int w11 = hVar.w();
        y(w11);
        int b10 = hVar.b() + w11;
        do {
            list.add(Integer.valueOf(hVar.k()));
        } while (hVar.b() < b10);
    }

    public final void k(List<Long> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof e0;
        h hVar = this.f10411a;
        if (z10) {
            e0 e0Var = (e0) list;
            int i10 = this.f10412b & 7;
            if (i10 != 1) {
                if (i10 == 2) {
                    int w10 = hVar.w();
                    z(w10);
                    int b9 = hVar.b() + w10;
                    do {
                        e0Var.h(hVar.l());
                    } while (hVar.b() < b9);
                    return;
                }
                int i11 = InvalidProtocolBufferException.f10326c;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                e0Var.h(hVar.l());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i12 = this.f10412b & 7;
        if (i12 != 1) {
            if (i12 == 2) {
                int w11 = hVar.w();
                z(w11);
                int b10 = hVar.b() + w11;
                do {
                    list.add(Long.valueOf(hVar.l()));
                } while (hVar.b() < b10);
                return;
            }
            int i13 = InvalidProtocolBufferException.f10326c;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(Long.valueOf(hVar.l()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void l(List<Float> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof s;
        h hVar = this.f10411a;
        if (z10) {
            s sVar = (s) list;
            int i10 = this.f10412b & 7;
            if (i10 != 2) {
                if (i10 != 5) {
                    int i11 = InvalidProtocolBufferException.f10326c;
                    throw new InvalidProtocolBufferException.InvalidWireTypeException();
                }
                do {
                    sVar.h(hVar.m());
                    if (hVar.c()) {
                        return;
                    } else {
                        v10 = hVar.v();
                    }
                } while (v10 == this.f10412b);
                this.f10414d = v10;
                return;
            }
            int w10 = hVar.w();
            y(w10);
            int b9 = hVar.b() + w10;
            do {
                sVar.h(hVar.m());
            } while (hVar.b() < b9);
            return;
        }
        int i12 = this.f10412b & 7;
        if (i12 != 2) {
            if (i12 != 5) {
                int i13 = InvalidProtocolBufferException.f10326c;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                list.add(Float.valueOf(hVar.m()));
                if (hVar.c()) {
                    return;
                } else {
                    v4 = hVar.v();
                }
            } while (v4 == this.f10412b);
            this.f10414d = v4;
            return;
        }
        int w11 = hVar.w();
        y(w11);
        int b10 = hVar.b() + w11;
        do {
            list.add(Float.valueOf(hVar.m()));
        } while (hVar.b() < b10);
    }

    public final void m(List<Integer> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof v;
        h hVar = this.f10411a;
        if (z10) {
            v vVar = (v) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        vVar.h(hVar.n());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                vVar.h(hVar.n());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Integer.valueOf(hVar.n()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(hVar.n()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void n(List<Long> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof e0;
        h hVar = this.f10411a;
        if (z10) {
            e0 e0Var = (e0) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        e0Var.h(hVar.o());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                e0Var.h(hVar.o());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Long.valueOf(hVar.o()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(hVar.o()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void o(List<Integer> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof v;
        h hVar = this.f10411a;
        if (z10) {
            v vVar = (v) list;
            int i10 = this.f10412b & 7;
            if (i10 != 2) {
                if (i10 != 5) {
                    int i11 = InvalidProtocolBufferException.f10326c;
                    throw new InvalidProtocolBufferException.InvalidWireTypeException();
                }
                do {
                    vVar.h(hVar.p());
                    if (hVar.c()) {
                        return;
                    } else {
                        v10 = hVar.v();
                    }
                } while (v10 == this.f10412b);
                this.f10414d = v10;
                return;
            }
            int w10 = hVar.w();
            y(w10);
            int b9 = hVar.b() + w10;
            do {
                vVar.h(hVar.p());
            } while (hVar.b() < b9);
            return;
        }
        int i12 = this.f10412b & 7;
        if (i12 != 2) {
            if (i12 != 5) {
                int i13 = InvalidProtocolBufferException.f10326c;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                list.add(Integer.valueOf(hVar.p()));
                if (hVar.c()) {
                    return;
                } else {
                    v4 = hVar.v();
                }
            } while (v4 == this.f10412b);
            this.f10414d = v4;
            return;
        }
        int w11 = hVar.w();
        y(w11);
        int b10 = hVar.b() + w11;
        do {
            list.add(Integer.valueOf(hVar.p()));
        } while (hVar.b() < b10);
    }

    public final void p(List<Long> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof e0;
        h hVar = this.f10411a;
        if (z10) {
            e0 e0Var = (e0) list;
            int i10 = this.f10412b & 7;
            if (i10 != 1) {
                if (i10 == 2) {
                    int w10 = hVar.w();
                    z(w10);
                    int b9 = hVar.b() + w10;
                    do {
                        e0Var.h(hVar.q());
                    } while (hVar.b() < b9);
                    return;
                }
                int i11 = InvalidProtocolBufferException.f10326c;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                e0Var.h(hVar.q());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i12 = this.f10412b & 7;
        if (i12 != 1) {
            if (i12 == 2) {
                int w11 = hVar.w();
                z(w11);
                int b10 = hVar.b() + w11;
                do {
                    list.add(Long.valueOf(hVar.q()));
                } while (hVar.b() < b10);
                return;
            }
            int i13 = InvalidProtocolBufferException.f10326c;
            throw new InvalidProtocolBufferException.InvalidWireTypeException();
        }
        do {
            list.add(Long.valueOf(hVar.q()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void q(List<Integer> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof v;
        h hVar = this.f10411a;
        if (z10) {
            v vVar = (v) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        vVar.h(hVar.r());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                vVar.h(hVar.r());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Integer.valueOf(hVar.r()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(hVar.r()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void r(List<Long> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof e0;
        h hVar = this.f10411a;
        if (z10) {
            e0 e0Var = (e0) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        e0Var.h(hVar.s());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                e0Var.h(hVar.s());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Long.valueOf(hVar.s()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(hVar.s()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void s(List<String> list, boolean z10) {
        String t7;
        int v4;
        int v10;
        if ((this.f10412b & 7) == 2) {
            boolean z11 = list instanceof c0;
            h hVar = this.f10411a;
            if (z11 && !z10) {
                c0 c0Var = (c0) list;
                do {
                    c0Var.o(e());
                    if (hVar.c()) {
                        return;
                    } else {
                        v10 = hVar.v();
                    }
                } while (v10 == this.f10412b);
                this.f10414d = v10;
                return;
            }
            do {
                if (z10) {
                    w(2);
                    t7 = hVar.u();
                } else {
                    w(2);
                    t7 = hVar.t();
                }
                list.add(t7);
                if (hVar.c()) {
                    return;
                } else {
                    v4 = hVar.v();
                }
            } while (v4 == this.f10412b);
            this.f10414d = v4;
            return;
        }
        int i10 = InvalidProtocolBufferException.f10326c;
        throw new InvalidProtocolBufferException.InvalidWireTypeException();
    }

    public final void t(List<Integer> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof v;
        h hVar = this.f10411a;
        if (z10) {
            v vVar = (v) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        vVar.h(hVar.w());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                vVar.h(hVar.w());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Integer.valueOf(hVar.w()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Integer.valueOf(hVar.w()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void u(List<Long> list) {
        int v4;
        int v10;
        boolean z10 = list instanceof e0;
        h hVar = this.f10411a;
        if (z10) {
            e0 e0Var = (e0) list;
            int i10 = this.f10412b & 7;
            if (i10 != 0) {
                if (i10 == 2) {
                    int b9 = hVar.b() + hVar.w();
                    do {
                        e0Var.h(hVar.x());
                    } while (hVar.b() < b9);
                    v(b9);
                    return;
                }
                throw InvalidProtocolBufferException.b();
            }
            do {
                e0Var.h(hVar.x());
                if (hVar.c()) {
                    return;
                } else {
                    v10 = hVar.v();
                }
            } while (v10 == this.f10412b);
            this.f10414d = v10;
            return;
        }
        int i11 = this.f10412b & 7;
        if (i11 != 0) {
            if (i11 == 2) {
                int b10 = hVar.b() + hVar.w();
                do {
                    list.add(Long.valueOf(hVar.x()));
                } while (hVar.b() < b10);
                v(b10);
                return;
            }
            throw InvalidProtocolBufferException.b();
        }
        do {
            list.add(Long.valueOf(hVar.x()));
            if (hVar.c()) {
                return;
            } else {
                v4 = hVar.v();
            }
        } while (v4 == this.f10412b);
        this.f10414d = v4;
    }

    public final void v(int i10) {
        if (this.f10411a.b() == i10) {
        } else {
            throw InvalidProtocolBufferException.e();
        }
    }

    public final void w(int i10) {
        if ((this.f10412b & 7) == i10) {
        } else {
            throw InvalidProtocolBufferException.b();
        }
    }

    public final boolean x() {
        int i10;
        h hVar = this.f10411a;
        if (!hVar.c() && (i10 = this.f10412b) != this.f10413c) {
            return hVar.y(i10);
        }
        return false;
    }
}
