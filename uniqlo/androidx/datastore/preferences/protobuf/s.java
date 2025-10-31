package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.o0;
import androidx.datastore.preferences.protobuf.s.b;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.y;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: FieldSet.java */
/* loaded from: classes.dex */
public final class s<T extends b<T>> {

    /* renamed from: d, reason: collision with root package name */
    public static final s f3218d = new s(0);

    /* renamed from: a, reason: collision with root package name */
    public final g1<T, Object> f3219a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3220b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3221c;

    /* compiled from: FieldSet.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3222a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f3223b;

        static {
            int[] iArr = new int[p1.values().length];
            f3223b = iArr;
            try {
                iArr[p1.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3223b[p1.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3223b[p1.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3223b[p1.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3223b[p1.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3223b[p1.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3223b[p1.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3223b[p1.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3223b[p1.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3223b[p1.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3223b[p1.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3223b[p1.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3223b[p1.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3223b[p1.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3223b[p1.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3223b[p1.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3223b[p1.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3223b[p1.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[q1.values().length];
            f3222a = iArr2;
            try {
                iArr2[q1.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3222a[q1.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3222a[q1.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3222a[q1.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f3222a[q1.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f3222a[q1.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f3222a[q1.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f3222a[q1.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f3222a[q1.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: FieldSet.java */
    /* loaded from: classes.dex */
    public interface b<T extends b<T>> extends Comparable<T> {
        void a();

        void b();

        q1 c();

        void f();

        void getNumber();

        w.a k(o0.a aVar, o0 o0Var);
    }

    public s() {
        int i10 = g1.f3111p;
        this.f3219a = new f1(16);
    }

    public static int b(p1 p1Var, int i10, Object obj) {
        int w02 = CodedOutputStream.w0(i10);
        if (p1Var == p1.GROUP) {
            w02 *= 2;
        }
        return c(p1Var, obj) + w02;
    }

    public static int c(p1 p1Var, Object obj) {
        switch (a.f3223b[p1Var.ordinal()]) {
            case 1:
                ((Double) obj).doubleValue();
                Logger logger = CodedOutputStream.f3067c;
                return 8;
            case 2:
                ((Float) obj).floatValue();
                Logger logger2 = CodedOutputStream.f3067c;
                return 4;
            case 3:
                return CodedOutputStream.A0(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.A0(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.n0(((Integer) obj).intValue());
            case 6:
                ((Long) obj).longValue();
                Logger logger3 = CodedOutputStream.f3067c;
                return 8;
            case 7:
                ((Integer) obj).intValue();
                Logger logger4 = CodedOutputStream.f3067c;
                return 4;
            case 8:
                ((Boolean) obj).booleanValue();
                Logger logger5 = CodedOutputStream.f3067c;
                return 1;
            case 9:
                Logger logger6 = CodedOutputStream.f3067c;
                return ((o0) obj).f();
            case 10:
                if (obj instanceof a0) {
                    return CodedOutputStream.p0((a0) obj);
                }
                Logger logger7 = CodedOutputStream.f3067c;
                int f10 = ((o0) obj).f();
                return CodedOutputStream.y0(f10) + f10;
            case 11:
                if (obj instanceof h) {
                    Logger logger8 = CodedOutputStream.f3067c;
                    int size = ((h) obj).size();
                    return CodedOutputStream.y0(size) + size;
                }
                return CodedOutputStream.v0((String) obj);
            case 12:
                if (obj instanceof h) {
                    Logger logger9 = CodedOutputStream.f3067c;
                    int size2 = ((h) obj).size();
                    return CodedOutputStream.y0(size2) + size2;
                }
                Logger logger10 = CodedOutputStream.f3067c;
                int length = ((byte[]) obj).length;
                return CodedOutputStream.y0(length) + length;
            case 13:
                return CodedOutputStream.y0(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).intValue();
                Logger logger11 = CodedOutputStream.f3067c;
                return 4;
            case 15:
                ((Long) obj).longValue();
                Logger logger12 = CodedOutputStream.f3067c;
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return CodedOutputStream.y0((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return CodedOutputStream.A0((longValue >> 63) ^ (longValue << 1));
            case 18:
                if (obj instanceof y.a) {
                    return CodedOutputStream.n0(((y.a) obj).getNumber());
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
        if (bVar.c() == q1.MESSAGE) {
            bVar.a();
            bVar.f();
            if (value instanceof a0) {
                ((b) entry.getKey()).getNumber();
                return CodedOutputStream.p0((a0) value) + CodedOutputStream.w0(3) + CodedOutputStream.x0(2, 0) + (CodedOutputStream.w0(1) * 2);
            }
            ((b) entry.getKey()).getNumber();
            int x02 = CodedOutputStream.x0(2, 0) + (CodedOutputStream.w0(1) * 2);
            int w02 = CodedOutputStream.w0(3);
            int f10 = ((o0) value).f();
            return CodedOutputStream.y0(f10) + f10 + w02 + x02;
        }
        return d(bVar, value);
    }

    public static <T extends b<T>> boolean j(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() == q1.MESSAGE) {
            key.a();
            Object value = entry.getValue();
            if (value instanceof o0) {
                if (!((o0) value).b()) {
                    return false;
                }
            } else {
                if (value instanceof a0) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if ((r2 instanceof androidx.datastore.preferences.protobuf.y.a) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if ((r2 instanceof byte[]) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if ((r2 instanceof androidx.datastore.preferences.protobuf.a0) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(p1 p1Var, Object obj) {
        Charset charset = y.f3241a;
        obj.getClass();
        boolean z10 = false;
        switch (a.f3222a[p1Var.getJavaType().ordinal()]) {
            case 1:
                z10 = obj instanceof Integer;
                break;
            case 2:
                z10 = obj instanceof Long;
                break;
            case 3:
                z10 = obj instanceof Float;
                break;
            case 4:
                z10 = obj instanceof Double;
                break;
            case 5:
                z10 = obj instanceof Boolean;
                break;
            case 6:
                z10 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof h)) {
                    break;
                }
                z10 = true;
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                    break;
                }
                z10 = true;
                break;
            case 9:
                if (!(obj instanceof o0)) {
                    break;
                }
                z10 = true;
                break;
        }
        if (z10) {
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void o(CodedOutputStream codedOutputStream, p1 p1Var, int i10, Object obj) {
        if (p1Var == p1.GROUP) {
            codedOutputStream.T0(i10, 3);
            ((o0) obj).i(codedOutputStream);
            codedOutputStream.T0(i10, 4);
            return;
        }
        codedOutputStream.T0(i10, p1Var.getWireType());
        switch (a.f3223b[p1Var.ordinal()]) {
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
                ((o0) obj).i(codedOutputStream);
                return;
            case 10:
                codedOutputStream.O0((o0) obj);
                return;
            case 11:
                if (obj instanceof h) {
                    codedOutputStream.G0((h) obj);
                    return;
                } else {
                    codedOutputStream.S0((String) obj);
                    return;
                }
            case 12:
                if (obj instanceof h) {
                    codedOutputStream.G0((h) obj);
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
                if (obj instanceof y.a) {
                    codedOutputStream.M0(((y.a) obj).getNumber());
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
    public final s<T> clone() {
        g1<T, Object> g1Var;
        s<T> sVar = new s<>();
        int i10 = 0;
        while (true) {
            g1Var = this.f3219a;
            if (i10 >= g1Var.f()) {
                break;
            }
            Map.Entry<T, Object> e10 = g1Var.e(i10);
            sVar.m(e10.getKey(), e10.getValue());
            i10++;
        }
        for (Map.Entry<T, Object> entry : g1Var.g()) {
            sVar.m(entry.getKey(), entry.getValue());
        }
        sVar.f3221c = this.f3221c;
        return sVar;
    }

    public final Object e(T t7) {
        Object obj = this.f3219a.get(t7);
        if (obj instanceof a0) {
            return ((a0) obj).a(null);
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        return this.f3219a.equals(((s) obj).f3219a);
    }

    public final int g() {
        g1<T, Object> g1Var;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            g1Var = this.f3219a;
            if (i10 >= g1Var.f()) {
                break;
            }
            Map.Entry<T, Object> e10 = g1Var.e(i10);
            i11 += d(e10.getKey(), e10.getValue());
            i10++;
        }
        for (Map.Entry<T, Object> entry : g1Var.g()) {
            i11 += d(entry.getKey(), entry.getValue());
        }
        return i11;
    }

    public final boolean h() {
        return this.f3219a.isEmpty();
    }

    public final int hashCode() {
        return this.f3219a.hashCode();
    }

    public final boolean i() {
        int i10 = 0;
        while (true) {
            g1<T, Object> g1Var = this.f3219a;
            if (i10 < g1Var.f()) {
                if (!j(g1Var.e(i10))) {
                    return false;
                }
                i10++;
            } else {
                Iterator<Map.Entry<T, Object>> it = g1Var.g().iterator();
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
        boolean z10 = this.f3221c;
        g1<T, Object> g1Var = this.f3219a;
        if (z10) {
            return new a0.b(g1Var.entrySet().iterator());
        }
        return g1Var.entrySet().iterator();
    }

    public final void l(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof a0) {
            value = ((a0) value).a(null);
        }
        key.a();
        q1 c10 = key.c();
        q1 q1Var = q1.MESSAGE;
        g1<T, Object> g1Var = this.f3219a;
        if (c10 == q1Var) {
            Object e10 = e(key);
            if (e10 == null) {
                if (value instanceof byte[]) {
                    byte[] bArr = (byte[]) value;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    value = bArr2;
                }
                g1Var.put(key, value);
                return;
            }
            g1Var.put(key, key.k(((o0) e10).c(), (o0) value).j());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr3 = (byte[]) value;
            byte[] bArr4 = new byte[bArr3.length];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            value = bArr4;
        }
        g1Var.put(key, value);
    }

    public final void m(T t7, Object obj) {
        t7.a();
        t7.b();
        n(null, obj);
        if (obj instanceof a0) {
            this.f3221c = true;
        }
        this.f3219a.put(t7, obj);
    }

    public s(int i10) {
        int i11 = g1.f3111p;
        f1 f1Var = new f1(0);
        this.f3219a = f1Var;
        if (!this.f3220b) {
            f1Var.j();
            this.f3220b = true;
        }
        if (this.f3220b) {
            return;
        }
        f1Var.j();
        this.f3220b = true;
    }
}
