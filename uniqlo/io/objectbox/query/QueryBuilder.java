package io.objectbox.query;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.h;
import io.objectbox.c;
import io.objectbox.exception.DbException;
import io.objectbox.f;

/* loaded from: classes2.dex */
public class QueryBuilder<T> {

    /* renamed from: a, reason: collision with root package name */
    public final io.objectbox.a<T> f17415a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17416b;

    /* renamed from: c, reason: collision with root package name */
    public long f17417c;

    /* renamed from: d, reason: collision with root package name */
    public long f17418d;

    /* renamed from: e, reason: collision with root package name */
    public a f17419e;

    /* renamed from: f, reason: collision with root package name */
    public wp.b<T> f17420f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f17421g;

    /* loaded from: classes2.dex */
    public enum a {
        NONE,
        AND,
        OR
    }

    /* loaded from: classes2.dex */
    public enum b {
        CASE_INSENSITIVE,
        CASE_SENSITIVE
    }

    public QueryBuilder(io.objectbox.a<T> aVar, long j10, String str) {
        this.f17419e = a.NONE;
        this.f17415a = aVar;
        this.f17416b = j10;
        long nativeCreate = nativeCreate(j10, str);
        this.f17417c = nativeCreate;
        if (nativeCreate != 0) {
            this.f17421g = false;
            return;
        }
        throw new DbException("Could not create native query builder");
    }

    private native long nativeBuild(long j10);

    private native long nativeCombine(long j10, long j11, long j12, boolean z10);

    private native long nativeCreate(long j10, String str);

    private native void nativeDestroy(long j10);

    private native long nativeEqual(long j10, int i10, long j11);

    private native long nativeEqual(long j10, int i10, String str, boolean z10);

    private native long nativeGreater(long j10, int i10, long j11, boolean z10);

    private native long nativeIn(long j10, int i10, long[] jArr, boolean z10);

    private native long nativeIn(long j10, int i10, String[] strArr, boolean z10);

    private native long nativeLink(long j10, long j11, int i10, int i11, int i12, int i13, boolean z10);

    private native long nativeNotNull(long j10, int i10);

    private native long nativeNull(long j10, int i10);

    private native void nativeOrder(long j10, int i10, int i11);

    public final Query<T> a() {
        if (!this.f17421g) {
            n();
            if (this.f17419e == a.NONE) {
                long nativeBuild = nativeBuild(this.f17417c);
                if (nativeBuild != 0) {
                    Query<T> query = new Query<>(this.f17415a, nativeBuild, this.f17420f);
                    synchronized (this) {
                        long j10 = this.f17417c;
                        if (j10 != 0) {
                            this.f17417c = 0L;
                            if (!this.f17421g) {
                                nativeDestroy(j10);
                            }
                        }
                    }
                    return query;
                }
                throw new DbException("Could not create native query");
            }
            throw new IllegalStateException("Incomplete logic condition. Use or()/and() between two conditions only.");
        }
        throw new IllegalStateException("This call is not supported on sub query builders (links)");
    }

    public final void b(long j10) {
        boolean z10;
        a aVar = this.f17419e;
        a aVar2 = a.NONE;
        if (aVar != aVar2) {
            if (aVar == a.OR) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f17418d = nativeCombine(this.f17417c, this.f17418d, j10, z10);
            this.f17419e = aVar2;
            return;
        }
        this.f17418d = j10;
    }

    public final void c(a aVar) {
        n();
        if (this.f17418d != 0) {
            if (this.f17419e == a.NONE) {
                this.f17419e = aVar;
                return;
            }
            throw new IllegalStateException("Another operator is pending. Use operators like and() and or() only between two conditions.");
        }
        throw new IllegalStateException("No previous condition. Use operators like and() and or() only between two conditions.");
    }

    public final void d(f fVar, long j10) {
        n();
        b(nativeEqual(this.f17417c, fVar.a(), j10));
    }

    public final void e(f fVar, String str, b bVar) {
        boolean z10;
        n();
        long j10 = this.f17417c;
        int a10 = fVar.a();
        if (bVar == b.CASE_SENSITIVE) {
            z10 = true;
        } else {
            z10 = false;
        }
        b(nativeEqual(j10, a10, str, z10));
    }

    public final void f(f fVar, boolean z10) {
        long j10;
        n();
        long j11 = this.f17417c;
        int a10 = fVar.a();
        if (z10) {
            j10 = 1;
        } else {
            j10 = 0;
        }
        b(nativeEqual(j11, a10, j10));
    }

    public final void finalize() {
        synchronized (this) {
            long j10 = this.f17417c;
            if (j10 != 0) {
                this.f17417c = 0L;
                if (!this.f17421g) {
                    nativeDestroy(j10);
                }
            }
        }
        super.finalize();
    }

    public final void g(long j10) {
        f<ProductCache> fVar = h.f8104e;
        n();
        b(nativeGreater(this.f17417c, fVar.a(), j10, false));
    }

    public final void h(f fVar, String[] strArr, b bVar) {
        boolean z10;
        n();
        long j10 = this.f17417c;
        int a10 = fVar.a();
        if (bVar == b.CASE_SENSITIVE) {
            z10 = true;
        } else {
            z10 = false;
        }
        b(nativeIn(j10, a10, strArr, z10));
    }

    public final void i(f fVar) {
        n();
        b(nativeNull(this.f17417c, fVar.a()));
    }

    public final <TARGET> QueryBuilder<TARGET> j(yp.b<?, TARGET> bVar) {
        boolean z10;
        c cVar;
        bVar.getClass();
        int i10 = 0;
        if (bVar.f37729d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        c<TARGET> cVar2 = bVar.f37727b;
        if (z10) {
            cVar = cVar2;
        } else {
            cVar = bVar.f37726a;
        }
        f<?> fVar = bVar.f37728c;
        if (fVar != null) {
            i10 = fVar.f17368b;
        }
        return new QueryBuilder<>(this.f17416b, nativeLink(this.f17417c, this.f17416b, cVar.getEntityId(), cVar2.getEntityId(), i10, 0, z10));
    }

    public final void k(f fVar, long[] jArr) {
        n();
        b(nativeIn(this.f17417c, fVar.a(), jArr, true));
    }

    public final void l(f fVar) {
        n();
        b(nativeNotNull(this.f17417c, fVar.a()));
    }

    public final void m(f fVar) {
        if (!this.f17421g) {
            n();
            if (this.f17419e == a.NONE) {
                nativeOrder(this.f17417c, fVar.a(), 1);
                return;
            }
            throw new IllegalStateException("Another operator is pending. Use operators like and() and or() only between two conditions.");
        }
        throw new IllegalStateException("This call is not supported on sub query builders (links)");
    }

    public final void n() {
        if (this.f17417c != 0) {
        } else {
            throw new IllegalStateException("This QueryBuilder has already been closed. Please use a new instance.");
        }
    }

    public QueryBuilder(long j10, long j11) {
        this.f17419e = a.NONE;
        this.f17415a = null;
        this.f17416b = j10;
        this.f17417c = j11;
        this.f17421g = true;
    }
}
