package io.objectbox.query;

import ag.x;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.a;
import io.objectbox.exception.DbException;
import java.io.Closeable;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import l7.k;
import r8.c;
import wp.b;
import wp.d;

/* loaded from: classes2.dex */
public class Query<T> implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final a<T> f17407a;

    /* renamed from: b, reason: collision with root package name */
    public final BoxStore f17408b;

    /* renamed from: c, reason: collision with root package name */
    public final d<T> f17409c;

    /* renamed from: d, reason: collision with root package name */
    public final List<wp.a<T, ?>> f17410d;

    /* renamed from: e, reason: collision with root package name */
    public final b<T> f17411e;

    /* renamed from: f, reason: collision with root package name */
    public final Comparator<T> f17412f;

    /* renamed from: i, reason: collision with root package name */
    public final int f17413i;

    /* renamed from: p, reason: collision with root package name */
    public volatile long f17414p;

    public Query(a aVar, long j10, b bVar) {
        this.f17407a = aVar;
        BoxStore boxStore = aVar.f17323a;
        this.f17408b = boxStore;
        this.f17413i = boxStore.f17317z;
        this.f17414p = j10;
        this.f17409c = new d<>(this, aVar);
        this.f17410d = null;
        this.f17411e = bVar;
        this.f17412f = null;
    }

    public final void C() {
        if (this.f17411e == null) {
        } else {
            throw new UnsupportedOperationException("Does not work with a filter. Only find() and forEach() support filters.");
        }
    }

    public final List<T> M() {
        return (List) a(new c(this, 3));
    }

    public final <R> R a(Callable<R> callable) {
        h();
        BoxStore boxStore = this.f17408b;
        int i10 = this.f17413i;
        if (i10 == 1) {
            return (R) boxStore.M(callable);
        }
        boxStore.getClass();
        if (i10 >= 1) {
            long j10 = 10;
            DbException e10 = null;
            for (int i11 = 1; i11 <= i10; i11++) {
                try {
                    return (R) boxStore.M(callable);
                } catch (DbException e11) {
                    e10 = e11;
                    boxStore.d0();
                    long j11 = boxStore.f17302b;
                    String nativeDiagnose = BoxStore.nativeDiagnose(j11);
                    System.err.println(i11 + " of " + i10 + " attempts of calling a read TX failed:");
                    e10.printStackTrace();
                    System.err.println(nativeDiagnose);
                    System.err.flush();
                    System.gc();
                    System.runFinalization();
                    boxStore.d0();
                    BoxStore.nativeCleanStaleReadTransactions(j11);
                    try {
                        Thread.sleep(j10);
                        j10 *= 2;
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                        throw e10;
                    }
                }
            }
            throw e10;
        }
        throw new IllegalArgumentException(x.f("Illegal value of attempts: ", i10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f17414p != 0) {
            long j10 = this.f17414p;
            this.f17414p = 0L;
            nativeDestroy(j10);
        }
    }

    public final long count() {
        h();
        C();
        a<T> aVar = this.f17407a;
        Cursor<T> e10 = aVar.e();
        try {
            Long valueOf = Long.valueOf(nativeCount(this.f17414p, e10.internalHandle()));
            aVar.j(e10);
            return valueOf.longValue();
        } catch (Throwable th2) {
            aVar.j(e10);
            throw th2;
        }
    }

    public final T d0() {
        C();
        if (this.f17412f == null) {
            return (T) a(new k(this, 2));
        }
        throw new UnsupportedOperationException("Does not work with a sorting comparator. Only find() supports sorting with a comparator.");
    }

    public final void e0() {
        h();
        C();
        a<T> aVar = this.f17407a;
        Cursor<T> f10 = aVar.f();
        try {
            Long valueOf = Long.valueOf(nativeRemove(this.f17414p, f10.internalHandle()));
            aVar.b(f10);
            aVar.k(f10);
            valueOf.longValue();
        } catch (Throwable th2) {
            aVar.k(f10);
            throw th2;
        }
    }

    public final void finalize() {
        close();
        super.finalize();
    }

    public final void h() {
        if (this.f17414p != 0) {
        } else {
            throw new IllegalStateException("This query is closed. Build and use a new one.");
        }
    }

    public native long nativeCount(long j10, long j11);

    public native void nativeDestroy(long j10);

    public native List<T> nativeFind(long j10, long j11, long j12, long j13);

    public native Object nativeFindFirst(long j10, long j11);

    public native Object nativeFindUnique(long j10, long j11);

    public native long nativeRemove(long j10, long j11);
}
