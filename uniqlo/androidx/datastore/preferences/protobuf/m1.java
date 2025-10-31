package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: UnsafeUtil.java */
/* loaded from: classes.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f3182a = Logger.getLogger(m1.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final Unsafe f3183b;

    /* renamed from: c, reason: collision with root package name */
    public static final Class<?> f3184c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f3185d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f3186e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f3187f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f3188g;
    public static final boolean h;

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes.dex */
    public static class a implements PrivilegedExceptionAction<Unsafe> {
        public static Unsafe a() {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Unsafe run() {
            return a();
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes.dex */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final boolean c(long j10, Object obj) {
            if (m1.h) {
                if (m1.h(j10, obj) != 0) {
                    return true;
                }
                return false;
            }
            if (m1.i(j10, obj) != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final byte d(long j10, Object obj) {
            if (m1.h) {
                return m1.h(j10, obj);
            }
            return m1.i(j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void k(Object obj, long j10, boolean z10) {
            if (m1.h) {
                m1.q(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                m1.r(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void l(Object obj, long j10, byte b9) {
            if (m1.h) {
                m1.q(obj, j10, b9);
            } else {
                m1.r(obj, j10, b9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void m(Object obj, long j10, double d5) {
            p(obj, j10, Double.doubleToLongBits(d5));
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void n(Object obj, long j10, float f10) {
            o(obj, Float.floatToIntBits(f10), j10);
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes.dex */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final boolean c(long j10, Object obj) {
            if (m1.h) {
                if (m1.h(j10, obj) != 0) {
                    return true;
                }
                return false;
            }
            if (m1.i(j10, obj) != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final byte d(long j10, Object obj) {
            if (m1.h) {
                return m1.h(j10, obj);
            }
            return m1.i(j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void k(Object obj, long j10, boolean z10) {
            if (m1.h) {
                m1.q(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                m1.r(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void l(Object obj, long j10, byte b9) {
            if (m1.h) {
                m1.q(obj, j10, b9);
            } else {
                m1.r(obj, j10, b9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void m(Object obj, long j10, double d5) {
            p(obj, j10, Double.doubleToLongBits(d5));
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void n(Object obj, long j10, float f10) {
            o(obj, Float.floatToIntBits(f10), j10);
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes.dex */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final boolean c(long j10, Object obj) {
            return this.f3189a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final byte d(long j10, Object obj) {
            return this.f3189a.getByte(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final double e(long j10, Object obj) {
            return this.f3189a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final float f(long j10, Object obj) {
            return this.f3189a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void k(Object obj, long j10, boolean z10) {
            this.f3189a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void l(Object obj, long j10, byte b9) {
            this.f3189a.putByte(obj, j10, b9);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void m(Object obj, long j10, double d5) {
            this.f3189a.putDouble(obj, j10, d5);
        }

        @Override // androidx.datastore.preferences.protobuf.m1.e
        public final void n(Object obj, long j10, float f10) {
            this.f3189a.putFloat(obj, j10, f10);
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes.dex */
    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        public final Unsafe f3189a;

        public e(Unsafe unsafe) {
            this.f3189a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f3189a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f3189a.arrayIndexScale(cls);
        }

        public abstract boolean c(long j10, Object obj);

        public abstract byte d(long j10, Object obj);

        public abstract double e(long j10, Object obj);

        public abstract float f(long j10, Object obj);

        public final int g(long j10, Object obj) {
            return this.f3189a.getInt(obj, j10);
        }

        public final long h(long j10, Object obj) {
            return this.f3189a.getLong(obj, j10);
        }

        public final Object i(long j10, Object obj) {
            return this.f3189a.getObject(obj, j10);
        }

        public final long j(Field field) {
            return this.f3189a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j10, boolean z10);

        public abstract void l(Object obj, long j10, byte b9);

        public abstract void m(Object obj, long j10, double d5);

        public abstract void n(Object obj, long j10, float f10);

        public final void o(Object obj, int i10, long j10) {
            this.f3189a.putInt(obj, j10, i10);
        }

        public final void p(Object obj, long j10, long j11) {
            this.f3189a.putLong(obj, j10, j11);
        }

        public final void q(Object obj, long j10, Object obj2) {
            this.f3189a.putObject(obj, j10, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        e eVar;
        Class<?> cls;
        boolean z10;
        Unsafe unsafe;
        boolean z11;
        boolean z12;
        boolean z13;
        Field d5;
        boolean z14;
        e eVar2;
        Unsafe o10 = o();
        f3183b = o10;
        f3184c = androidx.datastore.preferences.protobuf.d.f3091a;
        Class<?> cls2 = Long.TYPE;
        boolean e10 = e(cls2);
        Class<?> cls3 = Integer.TYPE;
        boolean e11 = e(cls3);
        if (o10 != null) {
            if (androidx.datastore.preferences.protobuf.d.a()) {
                if (e10) {
                    eVar = new c(o10);
                } else if (e11) {
                    eVar = new b(o10);
                }
            } else {
                eVar = new d(o10);
            }
            f3185d = eVar;
            if (o10 != null) {
                try {
                    cls = o10.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    cls.getMethod("getLong", Object.class, cls2);
                } catch (Throwable th2) {
                    f3182a.log(Level.WARNING, androidx.activity.b.e("platform method missing - proto runtime falling back to safer methods: ", th2));
                }
                if (d() != null) {
                    if (!androidx.datastore.preferences.protobuf.d.a()) {
                        cls.getMethod("getByte", cls2);
                        cls.getMethod("putByte", cls2, Byte.TYPE);
                        cls.getMethod("getInt", cls2);
                        cls.getMethod("putInt", cls2, cls3);
                        cls.getMethod("getLong", cls2);
                        cls.getMethod("putLong", cls2, cls2);
                        cls.getMethod("copyMemory", cls2, cls2, cls2);
                        cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                    }
                    z10 = true;
                    f3186e = z10;
                    unsafe = f3183b;
                    if (unsafe == null) {
                        z13 = true;
                        z11 = false;
                        z12 = false;
                    } else {
                        try {
                            Class<?> cls4 = unsafe.getClass();
                            try {
                                Class<?>[] clsArr = new Class[1];
                                boolean z15 = false;
                                try {
                                    clsArr[0] = Field.class;
                                    cls4.getMethod("objectFieldOffset", clsArr);
                                    cls4.getMethod("arrayBaseOffset", Class.class);
                                    Class<?>[] clsArr2 = new Class[1];
                                    try {
                                        clsArr2[0] = Class.class;
                                        cls4.getMethod("arrayIndexScale", clsArr2);
                                        Class<?>[] clsArr3 = new Class[2];
                                        clsArr3[0] = Object.class;
                                        Class<?> cls5 = Long.TYPE;
                                        boolean z16 = true;
                                        try {
                                            clsArr3[1] = cls5;
                                            cls4.getMethod("getInt", clsArr3);
                                            Class<?>[] clsArr4 = new Class[3];
                                            try {
                                                clsArr4[0] = Object.class;
                                                clsArr4[1] = cls5;
                                                clsArr4[2] = Integer.TYPE;
                                                cls4.getMethod("putInt", clsArr4);
                                                Class<?>[] clsArr5 = new Class[2];
                                                boolean z17 = false;
                                                try {
                                                    clsArr5[0] = Object.class;
                                                    boolean z18 = true;
                                                    try {
                                                        clsArr5[1] = cls5;
                                                        cls4.getMethod("getLong", clsArr5);
                                                        Class<?>[] clsArr6 = new Class[3];
                                                        clsArr6[0] = Object.class;
                                                        try {
                                                            clsArr6[1] = cls5;
                                                            clsArr6[2] = cls5;
                                                            cls4.getMethod("putLong", clsArr6);
                                                            Class<?>[] clsArr7 = new Class[2];
                                                            clsArr7[0] = Object.class;
                                                            z18 = true;
                                                            clsArr7[1] = cls5;
                                                            cls4.getMethod("getObject", clsArr7);
                                                            Class<?>[] clsArr8 = new Class[3];
                                                            z11 = false;
                                                            try {
                                                                clsArr8[0] = Object.class;
                                                                clsArr8[1] = cls5;
                                                                clsArr8[2] = Object.class;
                                                                cls4.getMethod("putObject", clsArr8);
                                                                if (androidx.datastore.preferences.protobuf.d.a()) {
                                                                    z13 = true;
                                                                    z12 = true;
                                                                    z11 = false;
                                                                } else {
                                                                    Class<?>[] clsArr9 = new Class[2];
                                                                    z17 = false;
                                                                    clsArr9[0] = Object.class;
                                                                    z18 = true;
                                                                    clsArr9[1] = cls5;
                                                                    cls4.getMethod("getByte", clsArr9);
                                                                    Class<?>[] clsArr10 = new Class[3];
                                                                    clsArr10[0] = Object.class;
                                                                    clsArr10[1] = cls5;
                                                                    clsArr10[2] = Byte.TYPE;
                                                                    cls4.getMethod("putByte", clsArr10);
                                                                    Class<?>[] clsArr11 = new Class[2];
                                                                    clsArr11[0] = Object.class;
                                                                    boolean z19 = true;
                                                                    try {
                                                                        clsArr11[1] = cls5;
                                                                        cls4.getMethod("getBoolean", clsArr11);
                                                                        Class<?>[] clsArr12 = new Class[3];
                                                                        z11 = false;
                                                                        try {
                                                                            clsArr12[0] = Object.class;
                                                                            clsArr12[1] = cls5;
                                                                            clsArr12[2] = Boolean.TYPE;
                                                                            cls4.getMethod("putBoolean", clsArr12);
                                                                            Class<?>[] clsArr13 = new Class[2];
                                                                            clsArr13[0] = Object.class;
                                                                            z19 = true;
                                                                            clsArr13[1] = cls5;
                                                                            cls4.getMethod("getFloat", clsArr13);
                                                                            Class<?>[] clsArr14 = new Class[3];
                                                                            z11 = false;
                                                                            clsArr14[0] = Object.class;
                                                                            clsArr14[1] = cls5;
                                                                            clsArr14[2] = Float.TYPE;
                                                                            cls4.getMethod("putFloat", clsArr14);
                                                                            Class<?>[] clsArr15 = new Class[2];
                                                                            z15 = false;
                                                                            clsArr15[0] = Object.class;
                                                                            z12 = true;
                                                                            try {
                                                                                clsArr15[1] = cls5;
                                                                                cls4.getMethod("getDouble", clsArr15);
                                                                                Class<?>[] clsArr16 = new Class[3];
                                                                                z11 = false;
                                                                                try {
                                                                                    clsArr16[0] = Object.class;
                                                                                    clsArr16[1] = cls5;
                                                                                    clsArr16[2] = Double.TYPE;
                                                                                    cls4.getMethod("putDouble", clsArr16);
                                                                                    z13 = true;
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    f3182a.log(Level.WARNING, androidx.activity.b.e("platform method missing - proto runtime falling back to safer methods: ", th));
                                                                                    z13 = z12;
                                                                                    z12 = z11;
                                                                                    f3187f = z12;
                                                                                    f3188g = b(byte[].class);
                                                                                    b(boolean[].class);
                                                                                    c(boolean[].class);
                                                                                    b(int[].class);
                                                                                    c(int[].class);
                                                                                    b(long[].class);
                                                                                    c(long[].class);
                                                                                    b(float[].class);
                                                                                    c(float[].class);
                                                                                    b(double[].class);
                                                                                    c(double[].class);
                                                                                    b(Object[].class);
                                                                                    c(Object[].class);
                                                                                    d5 = d();
                                                                                    if (d5 != null) {
                                                                                    }
                                                                                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                                                                                    }
                                                                                    h = z14;
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                z11 = false;
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            z12 = z19;
                                                                            f3182a.log(Level.WARNING, androidx.activity.b.e("platform method missing - proto runtime falling back to safer methods: ", th));
                                                                            z13 = z12;
                                                                            z12 = z11;
                                                                            f3187f = z12;
                                                                            f3188g = b(byte[].class);
                                                                            b(boolean[].class);
                                                                            c(boolean[].class);
                                                                            b(int[].class);
                                                                            c(int[].class);
                                                                            b(long[].class);
                                                                            c(long[].class);
                                                                            b(float[].class);
                                                                            c(float[].class);
                                                                            b(double[].class);
                                                                            c(double[].class);
                                                                            b(Object[].class);
                                                                            c(Object[].class);
                                                                            d5 = d();
                                                                            if (d5 != null) {
                                                                            }
                                                                            if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                                                                            }
                                                                            h = z14;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        z11 = false;
                                                                    }
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                z16 = z18;
                                                                z12 = z16;
                                                                f3182a.log(Level.WARNING, androidx.activity.b.e("platform method missing - proto runtime falling back to safer methods: ", th));
                                                                z13 = z12;
                                                                z12 = z11;
                                                                f3187f = z12;
                                                                f3188g = b(byte[].class);
                                                                b(boolean[].class);
                                                                c(boolean[].class);
                                                                b(int[].class);
                                                                c(int[].class);
                                                                b(long[].class);
                                                                c(long[].class);
                                                                b(float[].class);
                                                                c(float[].class);
                                                                b(double[].class);
                                                                c(double[].class);
                                                                b(Object[].class);
                                                                c(Object[].class);
                                                                d5 = d();
                                                                if (d5 != null) {
                                                                }
                                                                if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                                                                }
                                                                h = z14;
                                                            }
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            z11 = false;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        z11 = z17;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    z11 = z17;
                                                    z12 = true;
                                                    f3182a.log(Level.WARNING, androidx.activity.b.e("platform method missing - proto runtime falling back to safer methods: ", th));
                                                    z13 = z12;
                                                    z12 = z11;
                                                    f3187f = z12;
                                                    f3188g = b(byte[].class);
                                                    b(boolean[].class);
                                                    c(boolean[].class);
                                                    b(int[].class);
                                                    c(int[].class);
                                                    b(long[].class);
                                                    c(long[].class);
                                                    b(float[].class);
                                                    c(float[].class);
                                                    b(double[].class);
                                                    c(double[].class);
                                                    b(Object[].class);
                                                    c(Object[].class);
                                                    d5 = d();
                                                    if (d5 != null) {
                                                    }
                                                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                                                    }
                                                    h = z14;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                z11 = false;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            z11 = false;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        z11 = z15;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    z11 = false;
                                    z12 = true;
                                    f3182a.log(Level.WARNING, androidx.activity.b.e("platform method missing - proto runtime falling back to safer methods: ", th));
                                    z13 = z12;
                                    z12 = z11;
                                    f3187f = z12;
                                    f3188g = b(byte[].class);
                                    b(boolean[].class);
                                    c(boolean[].class);
                                    b(int[].class);
                                    c(int[].class);
                                    b(long[].class);
                                    c(long[].class);
                                    b(float[].class);
                                    c(float[].class);
                                    b(double[].class);
                                    c(double[].class);
                                    b(Object[].class);
                                    c(Object[].class);
                                    d5 = d();
                                    if (d5 != null) {
                                    }
                                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                                    }
                                    h = z14;
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                z11 = false;
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            z11 = false;
                        }
                    }
                    f3187f = z12;
                    f3188g = b(byte[].class);
                    b(boolean[].class);
                    c(boolean[].class);
                    b(int[].class);
                    c(int[].class);
                    b(long[].class);
                    c(long[].class);
                    b(float[].class);
                    c(float[].class);
                    b(double[].class);
                    c(double[].class);
                    b(Object[].class);
                    c(Object[].class);
                    d5 = d();
                    if (d5 != null && (eVar2 = f3185d) != null) {
                        eVar2.j(d5);
                    }
                    if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
                        z14 = z13;
                    } else {
                        z14 = z11;
                    }
                    h = z14;
                }
            }
            z10 = false;
            f3186e = z10;
            unsafe = f3183b;
            if (unsafe == null) {
            }
            f3187f = z12;
            f3188g = b(byte[].class);
            b(boolean[].class);
            c(boolean[].class);
            b(int[].class);
            c(int[].class);
            b(long[].class);
            c(long[].class);
            b(float[].class);
            c(float[].class);
            b(double[].class);
            c(double[].class);
            b(Object[].class);
            c(Object[].class);
            d5 = d();
            if (d5 != null) {
                eVar2.j(d5);
            }
            if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
            }
            h = z14;
        }
        eVar = null;
        f3185d = eVar;
        if (o10 != null) {
        }
        z10 = false;
        f3186e = z10;
        unsafe = f3183b;
        if (unsafe == null) {
        }
        f3187f = z12;
        f3188g = b(byte[].class);
        b(boolean[].class);
        c(boolean[].class);
        b(int[].class);
        c(int[].class);
        b(long[].class);
        c(long[].class);
        b(float[].class);
        c(float[].class);
        b(double[].class);
        c(double[].class);
        b(Object[].class);
        c(Object[].class);
        d5 = d();
        if (d5 != null) {
        }
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) {
        }
        h = z14;
    }

    public static <T> T a(Class<T> cls) {
        try {
            return (T) f3183b.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int b(Class<?> cls) {
        if (f3187f) {
            return f3185d.a(cls);
        }
        return -1;
    }

    public static void c(Class cls) {
        if (f3187f) {
            f3185d.b(cls);
        }
    }

    public static Field d() {
        Field field;
        Field field2;
        if (androidx.datastore.preferences.protobuf.d.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean e(Class<?> cls) {
        if (!androidx.datastore.preferences.protobuf.d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f3184c;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean f(long j10, Object obj) {
        return f3185d.c(j10, obj);
    }

    public static byte g(byte[] bArr, long j10) {
        return f3185d.d(f3188g + j10, bArr);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((l((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((l((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static double j(long j10, Object obj) {
        return f3185d.e(j10, obj);
    }

    public static float k(long j10, Object obj) {
        return f3185d.f(j10, obj);
    }

    public static int l(long j10, Object obj) {
        return f3185d.g(j10, obj);
    }

    public static long m(long j10, Object obj) {
        return f3185d.h(j10, obj);
    }

    public static Object n(long j10, Object obj) {
        return f3185d.i(j10, obj);
    }

    public static Unsafe o() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void p(byte[] bArr, long j10, byte b9) {
        f3185d.l(bArr, f3188g + j10, b9);
    }

    public static void q(Object obj, long j10, byte b9) {
        long j11 = (-4) & j10;
        int l10 = l(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        s(obj, ((255 & b9) << i10) | (l10 & (~(255 << i10))), j11);
    }

    public static void r(Object obj, long j10, byte b9) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        s(obj, ((255 & b9) << i10) | (l(j11, obj) & (~(255 << i10))), j11);
    }

    public static void s(Object obj, int i10, long j10) {
        f3185d.o(obj, i10, j10);
    }

    public static void t(Object obj, long j10, long j11) {
        f3185d.p(obj, j10, j11);
    }

    public static void u(Object obj, long j10, Object obj2) {
        f3185d.q(obj, j10, obj2);
    }
}
