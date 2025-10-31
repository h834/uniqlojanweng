package io.objectbox;

import ag.x;
import com.google.android.gms.common.api.a;
import io.objectbox.converter.PropertyConverter;
import io.objectbox.exception.DbException;
import io.objectbox.exception.DbSchemaException;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import n1.g;
import pt.b;

/* loaded from: classes2.dex */
public class BoxStore implements Closeable {
    public static Object A;
    public static final HashSet B = new HashSet();
    public static volatile Thread C;

    /* renamed from: a, reason: collision with root package name */
    public final String f17301a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17302b;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f17307i;

    /* renamed from: s, reason: collision with root package name */
    public final e f17311s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f17312t;
    public final boolean u;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f17314w;

    /* renamed from: y, reason: collision with root package name */
    public volatile int f17316y;

    /* renamed from: z, reason: collision with root package name */
    public final int f17317z;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f17303c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f17304d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f17305e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final pt.b<Class<?>> f17306f = new pt.b<>();

    /* renamed from: p, reason: collision with root package name */
    public final ConcurrentHashMap f17308p = new ConcurrentHashMap();

    /* renamed from: q, reason: collision with root package name */
    public final Set<Transaction> f17309q = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: r, reason: collision with root package name */
    public final vp.d f17310r = new vp.d(this);

    /* renamed from: v, reason: collision with root package name */
    public final ThreadLocal<Transaction> f17313v = new ThreadLocal<>();

    /* renamed from: x, reason: collision with root package name */
    public final Object f17315x = new Object();

    public BoxStore(b bVar) {
        boolean z10;
        boolean z11;
        A = bVar.f17331d;
        int i10 = vp.c.f33623a;
        File file = bVar.f17329b;
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new DbException("Is not a directory: " + file.getAbsolutePath());
            }
        } else if (!file.mkdirs()) {
            throw new DbException("Could not create directory: " + file.getAbsolutePath());
        }
        try {
            String canonicalPath = file.getCanonicalPath();
            this.f17301a = canonicalPath;
            HashSet hashSet = B;
            synchronized (hashSet) {
                m0(canonicalPath);
                if (!hashSet.add(canonicalPath)) {
                    throw new DbException("Another BoxStore is still open for this directory: " + canonicalPath + ". Hint: for most apps it's recommended to keep a BoxStore for the app's life time.");
                }
            }
            try {
                up.b bVar2 = new up.b();
                bVar2.f32780l = true;
                int e10 = bVar2.e(canonicalPath);
                bVar2.k(15);
                bVar2.b(0, e10);
                boolean z12 = bVar2.f32780l;
                bVar2.h(8, 0);
                ByteBuffer byteBuffer = bVar2.f32770a;
                int i11 = bVar2.f32771b - 8;
                bVar2.f32771b = i11;
                byteBuffer.putLong(i11, 1048576L);
                bVar2.j(2);
                int i12 = 0;
                bVar2.a(3, i12);
                bVar2.a(4, i12);
                int i13 = bVar.f17332e;
                if (i13 != 0) {
                    bVar2.a(12, i13);
                }
                int f10 = bVar2.f();
                bVar2.h(bVar2.f32772c, 4);
                bVar2.h(4, 0);
                int g4 = (bVar2.g() - f10) + 4;
                ByteBuffer byteBuffer2 = bVar2.f32770a;
                int i14 = bVar2.f32771b - 4;
                bVar2.f32771b = i14;
                byteBuffer2.putInt(i14, g4);
                bVar2.f32770a.position(bVar2.f32771b);
                bVar2.f32776g = true;
                long nativeCreateWithFlatOptions = nativeCreateWithFlatOptions(bVar2.i(), bVar.f17328a);
                this.f17302b = nativeCreateWithFlatOptions;
                if (nativeCreateWithFlatOptions != 0) {
                    int i15 = bVar.f17332e;
                    if (i15 != 0) {
                        if ((i15 & 1) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.f17312t = z10;
                        if ((2 & i15) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.u = z11;
                    } else {
                        this.u = false;
                        this.f17312t = false;
                    }
                    Iterator it = bVar.f17333f.iterator();
                    while (it.hasNext()) {
                        c cVar = (c) it.next();
                        try {
                            this.f17303c.put(cVar.getEntityClass(), cVar.getDbName());
                            int nativeRegisterEntityClass = nativeRegisterEntityClass(this.f17302b, cVar.getDbName(), cVar.getEntityClass());
                            this.f17304d.put(cVar.getEntityClass(), Integer.valueOf(nativeRegisterEntityClass));
                            this.f17306f.a(nativeRegisterEntityClass, cVar.getEntityClass());
                            this.f17305e.put(cVar.getEntityClass(), cVar);
                            for (f fVar : cVar.getAllProperties()) {
                                Class<?> cls = fVar.f17373i;
                                if (cls != null) {
                                    Class<? extends PropertyConverter> cls2 = fVar.f17372f;
                                    if (cls2 != null) {
                                        nativeRegisterCustomType(this.f17302b, nativeRegisterEntityClass, 0, fVar.f17371e, cls2, cls);
                                    } else {
                                        throw new RuntimeException("No converter class for custom type of " + fVar);
                                    }
                                }
                            }
                        } catch (RuntimeException e11) {
                            throw new RuntimeException("Could not setup up entity " + cVar.getEntityClass(), e11);
                        }
                    }
                    int i16 = this.f17306f.f27970d;
                    this.f17307i = new int[i16];
                    pt.b<Class<?>> bVar3 = this.f17306f;
                    long[] jArr = new long[bVar3.f27970d];
                    int i17 = 0;
                    for (b.a aVar : bVar3.f27967a) {
                        while (aVar != null) {
                            jArr[i17] = aVar.f27971a;
                            aVar = aVar.f27973c;
                            i17++;
                        }
                    }
                    for (int i18 = 0; i18 < i16; i18++) {
                        this.f17307i[i18] = (int) jArr[i18];
                    }
                    this.f17311s = new e(this);
                    this.f17317z = Math.max(0, 1);
                    return;
                }
                throw new DbException("Could not create native store");
            } catch (RuntimeException e12) {
                close();
                throw e12;
            }
        } catch (IOException e13) {
            throw new DbException("Could not verify dir", e13);
        }
    }

    public static void m0(String str) {
        HashSet hashSet = B;
        synchronized (hashSet) {
            if (!hashSet.contains(str)) {
                return;
            }
            Thread thread = C;
            if (thread != null && thread.isAlive()) {
                n0(str, false);
                return;
            }
            Thread thread2 = new Thread(new g(str, 29));
            thread2.setDaemon(true);
            C = thread2;
            thread2.start();
            try {
                thread2.join(500L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            HashSet hashSet2 = B;
            synchronized (hashSet2) {
                hashSet2.contains(str);
            }
        }
    }

    public static boolean n0(String str, boolean z10) {
        boolean contains;
        synchronized (B) {
            int i10 = 0;
            while (i10 < 5) {
                HashSet hashSet = B;
                if (!hashSet.contains(str)) {
                    break;
                }
                i10++;
                System.gc();
                if (z10 && i10 > 1) {
                    System.runFinalization();
                }
                System.gc();
                if (z10 && i10 > 1) {
                    System.runFinalization();
                }
                try {
                    hashSet.wait(100L);
                } catch (InterruptedException unused) {
                }
            }
            contains = B.contains(str);
        }
        return contains;
    }

    public static native long nativeBeginReadTx(long j10);

    public static native long nativeBeginTx(long j10);

    public static native int nativeCleanStaleReadTransactions(long j10);

    public static native long nativeCreateWithFlatOptions(byte[] bArr, byte[] bArr2);

    public static native void nativeDelete(long j10);

    public static native String nativeDiagnose(long j10);

    public static native void nativeRegisterCustomType(long j10, int i10, int i11, String str, Class<? extends PropertyConverter> cls, Class<?> cls2);

    public static native int nativeRegisterEntityClass(long j10, String str, Class<?> cls);

    public final <T> a<T> C(Class<T> cls) {
        a<T> aVar;
        a<T> aVar2 = (a) this.f17308p.get(cls);
        if (aVar2 == null) {
            if (this.f17303c.containsKey(cls)) {
                synchronized (this.f17308p) {
                    aVar = (a) this.f17308p.get(cls);
                    if (aVar == null) {
                        aVar = new a<>(this, cls);
                        this.f17308p.put(cls, aVar);
                    }
                }
                return aVar;
            }
            throw new IllegalArgumentException(cls + " is not a known entity. Please add it and trigger generation again.");
        }
        return aVar2;
    }

    public final <T> T M(Callable<T> callable) {
        ConcurrentHashMap concurrentHashMap = this.f17308p;
        ThreadLocal<Transaction> threadLocal = this.f17313v;
        if (threadLocal.get() == null) {
            Transaction a10 = a();
            threadLocal.set(a10);
            try {
                try {
                    return callable.call();
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException("Callable threw exception", e11);
                }
            } finally {
                threadLocal.remove();
                Iterator it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    ThreadLocal<Cursor<T>> threadLocal2 = ((a) it.next()).f17325c;
                    Cursor<T> cursor = threadLocal2.get();
                    if (cursor != null && cursor.getTx() == a10) {
                        threadLocal2.remove();
                        cursor.close();
                    }
                }
                a10.close();
            }
        }
        try {
            return callable.call();
        } catch (Exception e12) {
            throw new RuntimeException("Callable threw exception", e12);
        }
    }

    public final Transaction a() {
        d0();
        int i10 = this.f17316y;
        if (this.f17312t) {
            System.out.println("Begin read TX with commit count " + i10);
        }
        long nativeBeginReadTx = nativeBeginReadTx(this.f17302b);
        if (nativeBeginReadTx != 0) {
            Transaction transaction = new Transaction(this, nativeBeginReadTx, i10);
            synchronized (this.f17309q) {
                this.f17309q.add(transaction);
            }
            return transaction;
        }
        throw new DbException("Could not create native read transaction");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z10;
        ArrayList arrayList;
        synchronized (this) {
            z10 = this.f17314w;
            if (!this.f17314w) {
                this.f17314w = true;
                synchronized (this.f17309q) {
                    arrayList = new ArrayList(this.f17309q);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Transaction) it.next()).close();
                }
                long j10 = this.f17302b;
                if (j10 != 0) {
                    nativeDelete(j10);
                }
                this.f17310r.shutdown();
                e0();
            }
        }
        if (!z10) {
            HashSet hashSet = B;
            synchronized (hashSet) {
                hashSet.remove(this.f17301a);
                hashSet.notifyAll();
            }
        }
    }

    public final void d0() {
        if (!this.f17314w) {
        } else {
            throw new IllegalStateException("Store is closed");
        }
    }

    public final void e0() {
        try {
            if (!this.f17310r.awaitTermination(1L, TimeUnit.SECONDS)) {
                int activeCount = Thread.activeCount();
                System.err.println("Thread pool not terminated in time; printing stack traces...");
                Thread[] threadArr = new Thread[activeCount + 2];
                int enumerate = Thread.enumerate(threadArr);
                for (int i10 = 0; i10 < enumerate; i10++) {
                    System.err.println("Thread: " + threadArr[i10].getName());
                    Thread.dumpStack();
                }
            }
        } catch (InterruptedException e10) {
            e10.printStackTrace();
        }
    }

    public final void finalize() {
        close();
        super.finalize();
    }

    public final Transaction h() {
        d0();
        int i10 = this.f17316y;
        if (this.u) {
            System.out.println("Begin TX with commit count " + i10);
        }
        long nativeBeginTx = nativeBeginTx(this.f17302b);
        if (nativeBeginTx != 0) {
            Transaction transaction = new Transaction(this, nativeBeginTx, i10);
            synchronized (this.f17309q) {
                this.f17309q.add(transaction);
            }
            return transaction;
        }
        throw new DbException("Could not create native transaction");
    }

    public final Class<?> h0(int i10) {
        Object obj;
        long j10 = i10;
        int i11 = (((int) (j10 >>> 32)) ^ ((int) j10)) & a.e.API_PRIORITY_OTHER;
        pt.b<Class<?>> bVar = this.f17306f;
        b.a aVar = bVar.f27967a[i11 % bVar.f27968b];
        while (true) {
            if (aVar != null) {
                if (aVar.f27971a == j10) {
                    obj = aVar.f27972b;
                    break;
                }
                aVar = aVar.f27973c;
            } else {
                obj = null;
                break;
            }
        }
        Class<?> cls = (Class) obj;
        if (cls != null) {
            return cls;
        }
        throw new DbSchemaException(x.f("No entity registered for type ID ", i10));
    }

    public final int i0(Class<?> cls) {
        Integer num = (Integer) this.f17304d.get(cls);
        if (num != null) {
            return num.intValue();
        }
        throw new DbSchemaException("No entity registered for " + cls);
    }

    public final void s0(Runnable runnable) {
        ThreadLocal<Transaction> threadLocal = this.f17313v;
        Transaction transaction = threadLocal.get();
        if (transaction == null) {
            Transaction h = h();
            threadLocal.set(h);
            try {
                runnable.run();
                h.h();
                return;
            } finally {
                threadLocal.remove();
                h.close();
            }
        }
        if (!transaction.f17320c) {
            runnable.run();
            return;
        }
        throw new IllegalStateException("Cannot start a transaction while a read only transaction is active");
    }
}
