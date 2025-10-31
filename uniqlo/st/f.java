package st;

import hr.c0;
import hr.p0;
import hr.q0;
import java.lang.reflect.Type;
import java.util.Objects;
import rt.r;
import wq.j;
import wq.o;

/* compiled from: RxJava3CallAdapter.java */
/* loaded from: classes2.dex */
public final class f<R> implements rt.c<R, Object> {

    /* renamed from: a, reason: collision with root package name */
    public final Type f31370a;

    /* renamed from: b, reason: collision with root package name */
    public final o f31371b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f31372c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f31373d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f31374e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f31375f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f31376g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f31377i;

    public f(Type type, o oVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f31370a = type;
        this.f31371b = oVar;
        this.f31372c = z10;
        this.f31373d = z11;
        this.f31374e = z12;
        this.f31375f = z13;
        this.f31376g = z14;
        this.h = z15;
        this.f31377i = z16;
    }

    @Override // rt.c
    public final Type a() {
        return this.f31370a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    @Override // rt.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r rVar) {
        j cVar;
        j aVar;
        o oVar;
        Object eVar;
        if (this.f31372c) {
            cVar = new b(rVar);
        } else {
            cVar = new c(rVar);
        }
        if (this.f31373d) {
            aVar = new e(cVar);
        } else {
            if (this.f31374e) {
                aVar = new a(cVar);
            }
            oVar = this.f31371b;
            if (oVar != null) {
                cVar = cVar.x(oVar);
            }
            if (!this.f31375f) {
                wq.a aVar2 = wq.a.LATEST;
                Objects.requireNonNull(aVar2, "strategy is null");
                er.c cVar2 = new er.c(cVar);
                int i10 = j.a.f34874a[aVar2.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                int i11 = wq.e.f34873a;
                                ar.b.a(i11, "capacity");
                                return new er.d(cVar2, i11);
                            }
                            eVar = new er.f(cVar2);
                        } else {
                            return cVar2;
                        }
                    } else {
                        eVar = new er.g(cVar2);
                    }
                } else {
                    eVar = new er.e(cVar2);
                }
                return eVar;
            }
            if (this.f31376g) {
                return new q0(cVar);
            }
            if (this.h) {
                return new p0(cVar);
            }
            if (this.f31377i) {
                return new c0(cVar);
            }
            return cVar;
        }
        cVar = aVar;
        oVar = this.f31371b;
        if (oVar != null) {
        }
        if (!this.f31375f) {
        }
    }
}
