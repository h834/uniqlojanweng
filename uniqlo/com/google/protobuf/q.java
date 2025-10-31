package com.google.protobuf;

import com.google.protobuf.n0;
import com.google.protobuf.q.b;
import com.google.protobuf.u;
import com.google.protobuf.w;
import com.google.protobuf.z;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: FieldSet.java */
/* loaded from: classes2.dex */
public final class q<T extends b<T>> {

    /* renamed from: d, reason: collision with root package name */
    public static final q f10449d = new q(0);

    /* renamed from: a, reason: collision with root package name */
    public final f1<T, Object> f10450a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10451b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10452c;

    /* compiled from: FieldSet.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10453a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f10454b;

        static {
            int[] iArr = new int[o1.values().length];
            f10454b = iArr;
            try {
                iArr[o1.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10454b[o1.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10454b[o1.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10454b[o1.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10454b[o1.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10454b[o1.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10454b[o1.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10454b[o1.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10454b[o1.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10454b[o1.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10454b[o1.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10454b[o1.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10454b[o1.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10454b[o1.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10454b[o1.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10454b[o1.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10454b[o1.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f10454b[o1.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[p1.values().length];
            f10453a = iArr2;
            try {
                iArr2[p1.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f10453a[p1.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f10453a[p1.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f10453a[p1.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f10453a[p1.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f10453a[p1.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f10453a[p1.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f10453a[p1.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f10453a[p1.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: FieldSet.java */
    /* loaded from: classes2.dex */
    public interface b<T extends b<T>> extends Comparable<T> {
        void a();

        void b();

        p1 c();

        void f();

        u.a g(n0.a aVar, n0 n0Var);

        void getNumber();
    }

    public q() {
        int i10 = f1.f10357p;
        this.f10450a = new e1(16);
    }

    public static int b(o1 o1Var, int i10, Object obj) {
        int w02 = CodedOutputStream.w0(i10);
        if (o1Var == o1.GROUP) {
            w02 *= 2;
        }
        return c(o1Var, obj) + w02;
    }

    public static int c(o1 o1Var, Object obj) {
        switch (a.f10454b[o1Var.ordinal()]) {
            case 1:
                ((Double) obj).doubleValue();
                Logger logger = CodedOutputStream.f10316c;
                return 8;
            case 2:
                ((Float) obj).floatValue();
                Logger logger2 = CodedOutputStream.f10316c;
                return 4;
            case 3:
                return CodedOutputStream.A0(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.A0(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.n0(((Integer) obj).intValue());
            case 6:
                ((Long) obj).longValue();
                Logger logger3 = CodedOutputStream.f10316c;
                return 8;
            case 7:
                ((Integer) obj).intValue();
                Logger logger4 = CodedOutputStream.f10316c;
                return 4;
            case 8:
                ((Boolean) obj).booleanValue();
                Logger logger5 = CodedOutputStream.f10316c;
                return 1;
            case 9:
                Logger logger6 = CodedOutputStream.f10316c;
                return ((n0) obj).f();
            case 10:
                if (obj instanceof z) {
                    return CodedOutputStream.p0((z) obj);
                }
                Logger logger7 = CodedOutputStream.f10316c;
                int f10 = ((n0) obj).f();
                return CodedOutputStream.y0(f10) + f10;
            case 11:
                if (obj instanceof g) {
                    Logger logger8 = CodedOutputStream.f10316c;
                    int size = ((g) obj).size();
                    return CodedOutputStream.y0(size) + size;
                }
                return CodedOutputStream.v0((String) obj);
            case 12:
                if (obj instanceof g) {
                    Logger logger9 = CodedOutputStream.f10316c;
                    int size2 = ((g) obj).size();
                    return CodedOutputStream.y0(size2) + size2;
                }
                Logger logger10 = CodedOutputStream.f10316c;
                int length = ((byte[]) obj).length;
                return CodedOutputStream.y0(length) + length;
            case 13:
                return CodedOutputStream.y0(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                Logger logger11 = CodedOutputStream.f10316c;
                return 4;
            case 15:
                ((Long) obj).longValue();
                Logger logger12 = CodedOutputStream.f10316c;
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return CodedOutputStream.y0((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return CodedOutputStream.A0((longValue >> 63) ^ (longValue << 1));
            case 18:
                if (obj instanceof w.a) {
                    return CodedOutputStream.n0(((w.a) obj).getNumber());
                }
                return CodedOutputStream.n0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b<?> bVar, Object obj) {
        bVar.b();
        bVar.getNumber();
        bVar.a();
        return b(null, 0, obj);
    }

    public static int f(Map.Entry entry) {
        b bVar = (b) entry.getKey();
        Object value = entry.getValue();
        if (bVar.c() == p1.MESSAGE) {
            bVar.a();
            bVar.f();
            if (value instanceof z) {
                ((b) entry.getKey()).getNumber();
                return CodedOutputStream.p0((z) value) + CodedOutputStream.w0(3) + CodedOutputStream.x0(2, 0) + (CodedOutputStream.w0(1) * 2);
            }
            ((b) entry.getKey()).getNumber();
            int x02 = CodedOutputStream.x0(2, 0) + (CodedOutputStream.w0(1) * 2);
            int w02 = CodedOutputStream.w0(3);
            int f10 = ((n0) value).f();
            return CodedOutputStream.y0(f10) + f10 + w02 + x02;
        }
        return d(bVar, value);
    }

    public static <T extends b<T>> boolean j(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() != p1.MESSAGE) {
            return true;
        }
        key.a();
        Object value = entry.getValue();
        if (value instanceof o0) {
            return ((o0) value).b();
        }
        if (value instanceof z) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static void o(b bVar, Object obj) {
        bVar.b();
        Charset charset = w.f10490a;
        obj.getClass();
        int[] iArr = a.f10453a;
        throw null;
    }

    public static void p(CodedOutputStream codedOutputStream, o1 o1Var, int i10, Object obj) {
        if (o1Var == o1.GROUP) {
            codedOutputStream.T0(i10, 3);
            ((n0) obj).j(codedOutputStream);
            codedOutputStream.T0(i10, 4);
            return;
        }
        codedOutputStream.T0(i10, o1Var.getWireType());
        switch (a.f10454b[o1Var.ordinal()]) {
            case 1:
                codedOutputStream.K0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 2:
                codedOutputStream.I0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 3:
                codedOutputStream.X0(((Long) obj).longValue());
                return;
            case 4:
                codedOutputStream.X0(((Long) obj).longValue());
                return;
            case 5:
                codedOutputStream.M0(((Integer) obj).intValue());
                return;
            case 6:
                codedOutputStream.K0(((Long) obj).longValue());
                return;
            case 7:
                codedOutputStream.I0(((Integer) obj).intValue());
                return;
            case 8:
                codedOutputStream.C0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 9:
                ((n0) obj).j(codedOutputStream);
                return;
            case 10:
                codedOutputStream.O0((n0) obj);
                return;
            case 11:
                if (obj instanceof g) {
                    codedOutputStream.G0((g) obj);
                    return;
                } else {
                    codedOutputStream.S0((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof g) {
                    codedOutputStream.G0((g) obj);
                    return;
                } else {
                    byte[] bArr = (byte[]) obj;
                    codedOutputStream.E0(bArr, bArr.length);
                    return;
                }
            case 13:
                codedOutputStream.V0(((Integer) obj).intValue());
                return;
            case 14:
                codedOutputStream.I0(((Integer) obj).intValue());
                return;
            case 15:
                codedOutputStream.K0(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                codedOutputStream.V0((intValue >> 31) ^ (intValue << 1));
                return;
            case 17:
                long longValue = ((Long) obj).longValue();
                codedOutputStream.X0((longValue >> 63) ^ (longValue << 1));
                return;
            case 18:
                if (obj instanceof w.a) {
                    codedOutputStream.M0(((w.a) obj).getNumber());
                    return;
                } else {
                    codedOutputStream.M0(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final q<T> clone() {
        f1<T, Object> f1Var;
        q<T> qVar = new q<>();
        int i10 = 0;
        while (true) {
            f1Var = this.f10450a;
            if (i10 >= f1Var.f()) {
                break;
            }
            Map.Entry<T, Object> e10 = f1Var.e(i10);
            qVar.n(e10.getKey(), e10.getValue());
            i10++;
        }
        for (Map.Entry<T, Object> entry : f1Var.g()) {
            qVar.n(entry.getKey(), entry.getValue());
        }
        qVar.f10452c = this.f10452c;
        return qVar;
    }

    public final Object e(T t7) {
        Object obj = this.f10450a.get(t7);
        if (obj instanceof z) {
            return ((z) obj).a(null);
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        return this.f10450a.equals(((q) obj).f10450a);
    }

    public final int g() {
        f1<T, Object> f1Var;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            f1Var = this.f10450a;
            if (i10 >= f1Var.f()) {
                break;
            }
            Map.Entry<T, Object> e10 = f1Var.e(i10);
            i11 += d(e10.getKey(), e10.getValue());
            i10++;
        }
        for (Map.Entry<T, Object> entry : f1Var.g()) {
            i11 += d(entry.getKey(), entry.getValue());
        }
        return i11;
    }

    public final boolean h() {
        return this.f10450a.isEmpty();
    }

    public final int hashCode() {
        return this.f10450a.hashCode();
    }

    public final boolean i() {
        int i10 = 0;
        while (true) {
            f1<T, Object> f1Var = this.f10450a;
            if (i10 < f1Var.f()) {
                if (!j(f1Var.e(i10))) {
                    return false;
                }
                i10++;
            } else {
                Iterator<Map.Entry<T, Object>> it = f1Var.g().iterator();
                while (it.hasNext()) {
                    if (!j(it.next())) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public final Iterator<Map.Entry<T, Object>> k() {
        boolean z10 = this.f10452c;
        f1<T, Object> f1Var = this.f10450a;
        if (z10) {
            return new z.b(f1Var.entrySet().iterator());
        }
        return f1Var.entrySet().iterator();
    }

    public final void l() {
        if (this.f10451b) {
            return;
        }
        int i10 = 0;
        while (true) {
            f1<T, Object> f1Var = this.f10450a;
            if (i10 < f1Var.f()) {
                Map.Entry<T, Object> e10 = f1Var.e(i10);
                if (e10.getValue() instanceof u) {
                    u uVar = (u) e10.getValue();
                    uVar.getClass();
                    y0 y0Var = y0.f10492c;
                    y0Var.getClass();
                    y0Var.a(uVar.getClass()).b(uVar);
                    uVar.C();
                }
                i10++;
            } else {
                f1Var.j();
                this.f10451b = true;
                return;
            }
        }
    }

    public final void m(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof z) {
            value = ((z) value).a(null);
        }
        key.a();
        p1 c10 = key.c();
        p1 p1Var = p1.MESSAGE;
        f1<T, Object> f1Var = this.f10450a;
        if (c10 == p1Var) {
            Object e10 = e(key);
            if (e10 == null) {
                if (value instanceof byte[]) {
                    byte[] bArr = (byte[]) value;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    value = bArr2;
                }
                f1Var.put(key, value);
                return;
            }
            f1Var.put(key, key.g(((n0) e10).c(), (n0) value).q());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr3 = (byte[]) value;
            byte[] bArr4 = new byte[bArr3.length];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            value = bArr4;
        }
        f1Var.put(key, value);
    }

    public final void n(T t7, Object obj) {
        t7.a();
        o(t7, obj);
        throw null;
    }

    public q(int i10) {
        int i11 = f1.f10357p;
        this.f10450a = new e1(0);
        l();
        l();
    }
}
