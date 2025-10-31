package wq;

import ar.a;
import com.google.android.gms.common.api.a;
import hr.a1;
import hr.e0;
import hr.h0;
import hr.i0;
import hr.o0;
import hr.s0;
import hr.w0;
import hr.y;
import hr.y0;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: Observable.java */
/* loaded from: classes2.dex */
public abstract class j<T> implements m<T> {

    /* compiled from: Observable.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34874a;

        static {
            int[] iArr = new int[wq.a.values().length];
            f34874a = iArr;
            try {
                iArr[wq.a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34874a[wq.a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34874a[wq.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34874a[wq.a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static y0 A(long j10, TimeUnit timeUnit, o oVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(oVar, "scheduler is null");
        return new y0(Math.max(j10, 0L), timeUnit, oVar);
    }

    public static j B(j jVar, j jVar2, j jVar3, yq.f fVar) {
        Objects.requireNonNull(jVar, "source1 is null");
        Objects.requireNonNull(jVar2, "source2 is null");
        Objects.requireNonNull(jVar3, "source3 is null");
        return C(new a.b(fVar), e.f34873a, jVar, jVar2, jVar3);
    }

    @SafeVarargs
    public static j C(yq.j jVar, int i10, m... mVarArr) {
        if (mVarArr.length == 0) {
            return hr.q.f16424a;
        }
        ar.b.a(i10, "bufferSize");
        return new a1(mVarArr, jVar, i10);
    }

    public static j e(j jVar, j jVar2, j jVar3, yq.f fVar) {
        Objects.requireNonNull(jVar, "source1 is null");
        Objects.requireNonNull(jVar2, "source2 is null");
        Objects.requireNonNull(jVar3, "source3 is null");
        return g(new m[]{jVar, jVar2, jVar3}, new a.b(fVar), e.f34873a);
    }

    public static j f(j jVar, j jVar2, yq.b bVar) {
        Objects.requireNonNull(jVar, "source1 is null");
        Objects.requireNonNull(jVar2, "source2 is null");
        return g(new m[]{jVar, jVar2}, new a.C0063a(bVar), e.f34873a);
    }

    public static <T, R> j<R> g(m<? extends T>[] mVarArr, yq.j<? super Object[], ? extends R> jVar, int i10) {
        if (mVarArr.length == 0) {
            return hr.q.f16424a;
        }
        ar.b.a(i10, "bufferSize");
        return new hr.f(mVarArr, jVar, i10 << 1);
    }

    @SafeVarargs
    public static <T> j<T> o(T... tArr) {
        if (tArr.length == 0) {
            return hr.q.f16424a;
        }
        if (tArr.length == 1) {
            return p(tArr[0]);
        }
        return new y(tArr);
    }

    public static e0 p(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return new e0(obj);
    }

    public static j q(j jVar, j jVar2) {
        Objects.requireNonNull(jVar, "source1 is null");
        Objects.requireNonNull(jVar2, "source2 is null");
        return o(jVar, jVar2).n(ar.a.f6226a, 2);
    }

    public static y0 z(long j10, TimeUnit timeUnit) {
        return A(j10, timeUnit, sr.a.f31336b);
    }

    @Override // wq.m
    public final void d(n<? super T> nVar) {
        Objects.requireNonNull(nVar, "observer is null");
        try {
            w(nVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            fe.b.o(th2);
            rr.a.a(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final hr.i h(long j10, TimeUnit timeUnit) {
        kr.b bVar = sr.a.f31336b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        return new hr.i(this, j10, timeUnit, bVar);
    }

    public final hr.j i(long j10, TimeUnit timeUnit) {
        kr.b bVar = sr.a.f31336b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        return new hr.j(this, j10, timeUnit, bVar);
    }

    public final hr.k j() {
        return new hr.k(this, ar.a.f6226a);
    }

    public final hr.p k(Object obj) {
        Objects.requireNonNull(obj, "defaultItem is null");
        return new hr.p(this, obj);
    }

    public final hr.p l() {
        return new hr.p(this, null);
    }

    public final <R> j<R> m(yq.j<? super T, ? extends m<? extends R>> jVar) {
        return n(jVar, a.e.API_PRIORITY_OTHER);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final j n(yq.j jVar, int i10) {
        int i11 = e.f34873a;
        ar.b.a(i10, "maxConcurrency");
        ar.b.a(i11, "bufferSize");
        if (this instanceof br.d) {
            Object obj = ((br.d) this).get();
            if (obj == null) {
                return hr.q.f16424a;
            }
            return new o0.b(jVar, obj);
        }
        return new hr.t(this, jVar, i10, i11);
    }

    public final h0 r(o oVar) {
        int i10 = e.f34873a;
        Objects.requireNonNull(oVar, "scheduler is null");
        ar.b.a(i10, "bufferSize");
        return new h0(this, oVar, i10);
    }

    public final i0 s() {
        return new i0(this);
    }

    public final hr.g t(Object obj) {
        return new hr.g(o(p(obj), this), e.f34873a, nr.d.BOUNDARY);
    }

    public final cr.k u(yq.e eVar) {
        return (cr.k) v(eVar, ar.a.f6230e, ar.a.f6228c);
    }

    public final xq.b v(yq.e<? super T> eVar, yq.e<? super Throwable> eVar2, yq.a aVar) {
        Objects.requireNonNull(eVar, "onNext is null");
        Objects.requireNonNull(eVar2, "onError is null");
        Objects.requireNonNull(aVar, "onComplete is null");
        cr.k kVar = new cr.k(eVar, eVar2, aVar);
        d(kVar);
        return kVar;
    }

    public abstract void w(n<? super T> nVar);

    public final s0 x(o oVar) {
        Objects.requireNonNull(oVar, "scheduler is null");
        return new s0(this, oVar);
    }

    public final w0 y(long j10, TimeUnit timeUnit) {
        kr.b bVar = sr.a.f31336b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar, "scheduler is null");
        return new w0(this, j10, timeUnit, bVar);
    }
}
