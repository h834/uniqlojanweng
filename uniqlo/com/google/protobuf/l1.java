package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: UnsafeUtil.java */
/* loaded from: classes2.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final Unsafe f10431a;

    /* renamed from: b, reason: collision with root package name */
    public static final Class<?> f10432b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f10433c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f10434d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f10435e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f10436f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f10437g;

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes2.dex */
    public class a implements PrivilegedExceptionAction<Unsafe> {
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
    /* loaded from: classes2.dex */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.l1.e
        public final boolean c(long j10, Object obj) {
            if (l1.f10437g) {
                if (l1.i(j10, obj) != 0) {
                    return true;
                }
                return false;
            }
            if (l1.j(j10, obj) != 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.l1.e
        public final byte d(long j10, Object obj) {
            if (l1.f10437g) {
                return l1.i(j10, obj);
            }
            return l1.j(j10, obj);
        }

        @Override // com.google.protobuf.l1.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // com.google.protobuf.l1.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // com.google.protobuf.l1.e
        public final void k(Object obj, long j10, boolean z10) {
            if (l1.f10437g) {
                l1.r(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                l1.s(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.protobuf.l1.e
        public final void l(Object obj, long j10, byte b9) {
            if (l1.f10437g) {
                l1.r(obj, j10, b9);
            } else {
                l1.s(obj, j10, b9);
            }
        }

        @Override // com.google.protobuf.l1.e
        public final void m(Object obj, long j10, double d5) {
            p(obj, j10, Double.doubleToLongBits(d5));
        }

        @Override // com.google.protobuf.l1.e
        public final void n(Object obj, long j10, float f10) {
            o(obj, Float.floatToIntBits(f10), j10);
        }

        @Override // com.google.protobuf.l1.e
        public final boolean s() {
            return false;
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes2.dex */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.l1.e
        public final boolean c(long j10, Object obj) {
            if (l1.f10437g) {
                if (l1.i(j10, obj) != 0) {
                    return true;
                }
                return false;
            }
            if (l1.j(j10, obj) != 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.l1.e
        public final byte d(long j10, Object obj) {
            if (l1.f10437g) {
                return l1.i(j10, obj);
            }
            return l1.j(j10, obj);
        }

        @Override // com.google.protobuf.l1.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // com.google.protobuf.l1.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // com.google.protobuf.l1.e
        public final void k(Object obj, long j10, boolean z10) {
            if (l1.f10437g) {
                l1.r(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                l1.s(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.protobuf.l1.e
        public final void l(Object obj, long j10, byte b9) {
            if (l1.f10437g) {
                l1.r(obj, j10, b9);
            } else {
                l1.s(obj, j10, b9);
            }
        }

        @Override // com.google.protobuf.l1.e
        public final void m(Object obj, long j10, double d5) {
            p(obj, j10, Double.doubleToLongBits(d5));
        }

        @Override // com.google.protobuf.l1.e
        public final void n(Object obj, long j10, float f10) {
            o(obj, Float.floatToIntBits(f10), j10);
        }

        @Override // com.google.protobuf.l1.e
        public final boolean s() {
            return false;
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes2.dex */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.l1.e
        public final boolean c(long j10, Object obj) {
            return this.f10438a.getBoolean(obj, j10);
        }

        @Override // com.google.protobuf.l1.e
        public final byte d(long j10, Object obj) {
            return this.f10438a.getByte(obj, j10);
        }

        @Override // com.google.protobuf.l1.e
        public final double e(long j10, Object obj) {
            return this.f10438a.getDouble(obj, j10);
        }

        @Override // com.google.protobuf.l1.e
        public final float f(long j10, Object obj) {
            return this.f10438a.getFloat(obj, j10);
        }

        @Override // com.google.protobuf.l1.e
        public final void k(Object obj, long j10, boolean z10) {
            this.f10438a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.protobuf.l1.e
        public final void l(Object obj, long j10, byte b9) {
            this.f10438a.putByte(obj, j10, b9);
        }

        @Override // com.google.protobuf.l1.e
        public final void m(Object obj, long j10, double d5) {
            this.f10438a.putDouble(obj, j10, d5);
        }

        @Override // com.google.protobuf.l1.e
        public final void n(Object obj, long j10, float f10) {
            this.f10438a.putFloat(obj, j10, f10);
        }

        @Override // com.google.protobuf.l1.e
        public final boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f10438a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th2) {
                l1.a(th2);
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x0039 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.google.protobuf.l1.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean s() {
            boolean z10;
            Unsafe unsafe = this.f10438a;
            if (unsafe != null) {
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    cls.getMethod("getLong", Object.class, Long.TYPE);
                } catch (Throwable th2) {
                    l1.a(th2);
                }
                if (l1.e() != null) {
                    z10 = true;
                    if (z10) {
                        return false;
                    }
                    try {
                        Class<?> cls2 = unsafe.getClass();
                        Class<?> cls3 = Long.TYPE;
                        cls2.getMethod("getByte", cls3);
                        cls2.getMethod("putByte", cls3, Byte.TYPE);
                        cls2.getMethod("getInt", cls3);
                        cls2.getMethod("putInt", cls3, Integer.TYPE);
                        cls2.getMethod("getLong", cls3);
                        cls2.getMethod("putLong", cls3, cls3);
                        cls2.getMethod("copyMemory", cls3, cls3, cls3);
                        cls2.getMethod("copyMemory", Object.class, cls3, Object.class, cls3, cls3);
                        return true;
                    } catch (Throwable th3) {
                        l1.a(th3);
                        return false;
                    }
                }
            }
            z10 = false;
            if (z10) {
            }
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* loaded from: classes2.dex */
    public static abstract class e {

        /* renamed from: a, reason: collision with root package name */
        public final Unsafe f10438a;

        public e(Unsafe unsafe) {
            this.f10438a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f10438a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f10438a.arrayIndexScale(cls);
        }

        public abstract boolean c(long j10, Object obj);

        public abstract byte d(long j10, Object obj);

        public abstract double e(long j10, Object obj);

        public abstract float f(long j10, Object obj);

        public final int g(long j10, Object obj) {
            return this.f10438a.getInt(obj, j10);
        }

        public final long h(long j10, Object obj) {
            return this.f10438a.getLong(obj, j10);
        }

        public final Object i(long j10, Object obj) {
            return this.f10438a.getObject(obj, j10);
        }

        public final long j(Field field) {
            return this.f10438a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j10, boolean z10);

        public abstract void l(Object obj, long j10, byte b9);

        public abstract void m(Object obj, long j10, double d5);

        public abstract void n(Object obj, long j10, float f10);

        public final void o(Object obj, int i10, long j10) {
            this.f10438a.putInt(obj, j10, i10);
        }

        public final void p(Object obj, long j10, long j11) {
            this.f10438a.putLong(obj, j10, j11);
        }

        public final void q(Object obj, long j10, Object obj2) {
            this.f10438a.putObject(obj, j10, obj2);
        }

        public boolean r() {
            Unsafe unsafe = this.f10438a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                l1.a(th2);
                return false;
            }
        }

        public abstract boolean s();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    static {
        e eVar;
        boolean s10;
        boolean r10;
        Field e10;
        Unsafe p10 = p();
        f10431a = p10;
        f10432b = com.google.protobuf.d.f10338a;
        boolean f10 = f(Long.TYPE);
        boolean f11 = f(Integer.TYPE);
        if (p10 != null) {
            if (com.google.protobuf.d.a()) {
                if (f10) {
                    eVar = new c(p10);
                } else if (f11) {
                    eVar = new b(p10);
                }
            } else {
                eVar = new d(p10);
            }
            f10433c = eVar;
            boolean z10 = false;
            if (eVar != null) {
                s10 = false;
            } else {
                s10 = eVar.s();
            }
            f10434d = s10;
            if (eVar != null) {
                r10 = false;
            } else {
                r10 = eVar.r();
            }
            f10435e = r10;
            f10436f = c(byte[].class);
            c(boolean[].class);
            d(boolean[].class);
            c(int[].class);
            d(int[].class);
            c(long[].class);
            d(long[].class);
            c(float[].class);
            d(float[].class);
            c(double[].class);
            d(double[].class);
            c(Object[].class);
            d(Object[].class);
            e10 = e();
            if (e10 != null && eVar != null) {
                eVar.j(e10);
            }
            if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
                z10 = true;
            }
            f10437g = z10;
        }
        eVar = null;
        f10433c = eVar;
        boolean z102 = false;
        if (eVar != null) {
        }
        f10434d = s10;
        if (eVar != null) {
        }
        f10435e = r10;
        f10436f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        e10 = e();
        if (e10 != null) {
            eVar.j(e10);
        }
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) {
        }
        f10437g = z102;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(l1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static <T> T b(Class<T> cls) {
        try {
            return (T) f10431a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int c(Class<?> cls) {
        if (f10435e) {
            return f10433c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f10435e) {
            f10433c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (com.google.protobuf.d.a()) {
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

    public static boolean f(Class<?> cls) {
        if (!com.google.protobuf.d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f10432b;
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

    public static boolean g(long j10, Object obj) {
        return f10433c.c(j10, obj);
    }

    public static byte h(byte[] bArr, long j10) {
        return f10433c.d(f10436f + j10, bArr);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((m((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte j(long j10, Object obj) {
        return (byte) ((m((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static double k(long j10, Object obj) {
        return f10433c.e(j10, obj);
    }

    public static float l(long j10, Object obj) {
        return f10433c.f(j10, obj);
    }

    public static int m(long j10, Object obj) {
        return f10433c.g(j10, obj);
    }

    public static long n(long j10, Object obj) {
        return f10433c.h(j10, obj);
    }

    public static Object o(long j10, Object obj) {
        return f10433c.i(j10, obj);
    }

    public static Unsafe p() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void q(byte[] bArr, long j10, byte b9) {
        f10433c.l(bArr, f10436f + j10, b9);
    }

    public static void r(Object obj, long j10, byte b9) {
        long j11 = (-4) & j10;
        int m4 = m(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        t(obj, ((255 & b9) << i10) | (m4 & (~(255 << i10))), j11);
    }

    public static void s(Object obj, long j10, byte b9) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        t(obj, ((255 & b9) << i10) | (m(j11, obj) & (~(255 << i10))), j11);
    }

    public static void t(Object obj, int i10, long j10) {
        f10433c.o(obj, i10, j10);
    }

    public static void u(Object obj, long j10, long j11) {
        f10433c.p(obj, j10, j11);
    }

    public static void v(Object obj, long j10, Object obj2) {
        f10433c.q(obj, j10, obj2);
    }
}
