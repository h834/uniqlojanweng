package n6;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import n6.h;
import n6.m;
import r6.o;

/* compiled from: SourceGenerator.java */
/* loaded from: classes.dex */
public final class a0 implements h, h.a {

    /* renamed from: a, reason: collision with root package name */
    public final i<?> f24102a;

    /* renamed from: b, reason: collision with root package name */
    public final h.a f24103b;

    /* renamed from: c, reason: collision with root package name */
    public int f24104c;

    /* renamed from: d, reason: collision with root package name */
    public e f24105d;

    /* renamed from: e, reason: collision with root package name */
    public Object f24106e;

    /* renamed from: f, reason: collision with root package name */
    public volatile o.a<?> f24107f;

    /* renamed from: i, reason: collision with root package name */
    public f f24108i;

    public a0(i<?> iVar, h.a aVar) {
        this.f24102a = iVar;
        this.f24103b = aVar;
    }

    @Override // n6.h
    public final boolean a() {
        boolean z10;
        boolean z11;
        Object obj = this.f24106e;
        if (obj != null) {
            this.f24106e = null;
            int i10 = h7.f.f15608b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                k6.d<X> d5 = this.f24102a.d(obj);
                g gVar = new g(d5, obj, this.f24102a.f24138i);
                k6.e eVar = this.f24107f.f29079a;
                i<?> iVar = this.f24102a;
                this.f24108i = new f(eVar, iVar.f24143n);
                ((m.c) iVar.h).a().a(this.f24108i, gVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f24108i + ", data: " + obj + ", encoder: " + d5 + ", duration: " + h7.f.a(elapsedRealtimeNanos));
                }
                this.f24107f.f29081c.b();
                this.f24105d = new e(Collections.singletonList(this.f24107f.f29079a), this.f24102a, this);
            } catch (Throwable th2) {
                this.f24107f.f29081c.b();
                throw th2;
            }
        }
        e eVar2 = this.f24105d;
        if (eVar2 != null && eVar2.a()) {
            return true;
        }
        this.f24105d = null;
        this.f24107f = null;
        boolean z12 = false;
        while (!z12) {
            if (this.f24104c < this.f24102a.b().size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                break;
            }
            ArrayList b9 = this.f24102a.b();
            int i11 = this.f24104c;
            this.f24104c = i11 + 1;
            this.f24107f = (o.a) b9.get(i11);
            if (this.f24107f != null) {
                if (!this.f24102a.f24145p.c(this.f24107f.f29081c.e())) {
                    if (this.f24102a.c(this.f24107f.f29081c.a()) != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                    }
                }
                this.f24107f.f29081c.c(this.f24102a.f24144o, new z(this, this.f24107f));
                z12 = true;
            }
        }
        return z12;
    }

    @Override // n6.h
    public final void cancel() {
        o.a<?> aVar = this.f24107f;
        if (aVar != null) {
            aVar.f29081c.cancel();
        }
    }

    @Override // n6.h.a
    public final void d(k6.e eVar, Exception exc, l6.d<?> dVar, k6.a aVar) {
        this.f24103b.d(eVar, exc, dVar, this.f24107f.f29081c.e());
    }

    @Override // n6.h.a
    public final void e(k6.e eVar, Object obj, l6.d<?> dVar, k6.a aVar, k6.e eVar2) {
        this.f24103b.e(eVar, obj, dVar, this.f24107f.f29081c.e(), eVar);
    }

    @Override // n6.h.a
    public final void h() {
        throw new UnsupportedOperationException();
    }
}
