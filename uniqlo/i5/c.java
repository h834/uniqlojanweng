package i5;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import g5.l;
import h5.j0;
import h5.k0;
import h5.r;
import h5.t;
import h5.w;
import h5.x;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import l5.b;
import l5.e;
import l5.h;
import p5.s;
import p5.v;
import q5.p;
import ws.o1;

/* compiled from: GreedyScheduler.java */
/* loaded from: classes.dex */
public final class c implements t, l5.d, h5.d {

    /* renamed from: w, reason: collision with root package name */
    public static final String f16881w = l.f("GreedyScheduler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f16882a;

    /* renamed from: c, reason: collision with root package name */
    public final b f16884c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16885d;

    /* renamed from: i, reason: collision with root package name */
    public final r f16888i;

    /* renamed from: p, reason: collision with root package name */
    public final j0 f16889p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.work.a f16890q;

    /* renamed from: s, reason: collision with root package name */
    public Boolean f16892s;

    /* renamed from: t, reason: collision with root package name */
    public final e f16893t;
    public final s5.b u;

    /* renamed from: v, reason: collision with root package name */
    public final d f16894v;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f16883b = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Object f16886e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final x f16887f = new x();

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f16891r = new HashMap();

    /* compiled from: GreedyScheduler.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f16895a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16896b;

        public a(int i10, long j10) {
            this.f16895a = i10;
            this.f16896b = j10;
        }
    }

    public c(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull n5.l lVar, @NonNull r rVar, @NonNull k0 k0Var, @NonNull s5.b bVar) {
        this.f16882a = context;
        h5.c cVar = aVar.f5982f;
        this.f16884c = new b(this, cVar, aVar.f5979c);
        this.f16894v = new d(cVar, k0Var);
        this.u = bVar;
        this.f16893t = new e(lVar);
        this.f16890q = aVar;
        this.f16888i = rVar;
        this.f16889p = k0Var;
    }

    @Override // h5.t
    public final boolean a() {
        return false;
    }

    @Override // l5.d
    public final void b(@NonNull s sVar, @NonNull l5.b bVar) {
        p5.l a10 = v.a(sVar);
        boolean z10 = bVar instanceof b.a;
        j0 j0Var = this.f16889p;
        d dVar = this.f16894v;
        String str = f16881w;
        x xVar = this.f16887f;
        if (z10) {
            if (!xVar.a(a10)) {
                l.d().a(str, "Constraints met: Scheduling work ID " + a10);
                w d5 = xVar.d(a10);
                dVar.b(d5);
                j0Var.c(d5);
                return;
            }
            return;
        }
        l.d().a(str, "Constraints not met: Cancelling work ID " + a10);
        w b9 = xVar.b(a10);
        if (b9 != null) {
            dVar.a(b9);
            j0Var.a(b9, ((b.C0287b) bVar).f22177a);
        }
    }

    @Override // h5.t
    public final void c(@NonNull String str) {
        Runnable runnable;
        if (this.f16892s == null) {
            this.f16892s = Boolean.valueOf(p.a(this.f16882a, this.f16890q));
        }
        boolean booleanValue = this.f16892s.booleanValue();
        String str2 = f16881w;
        if (!booleanValue) {
            l.d().e(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.f16885d) {
            this.f16888i.a(this);
            this.f16885d = true;
        }
        l.d().a(str2, "Cancelling work ID " + str);
        b bVar = this.f16884c;
        if (bVar != null && (runnable = (Runnable) bVar.f16880d.remove(str)) != null) {
            bVar.f16878b.b(runnable);
        }
        for (w wVar : this.f16887f.c(str)) {
            this.f16894v.a(wVar);
            this.f16889p.b(wVar);
        }
    }

    @Override // h5.t
    public final void d(@NonNull s... sVarArr) {
        long max;
        if (this.f16892s == null) {
            this.f16892s = Boolean.valueOf(p.a(this.f16882a, this.f16890q));
        }
        if (!this.f16892s.booleanValue()) {
            l.d().e(f16881w, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.f16885d) {
            this.f16888i.a(this);
            this.f16885d = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (s spec : sVarArr) {
            if (!this.f16887f.a(v.a(spec))) {
                synchronized (this.f16886e) {
                    p5.l a10 = v.a(spec);
                    a aVar = (a) this.f16891r.get(a10);
                    if (aVar == null) {
                        int i10 = spec.f27078k;
                        this.f16890q.f5979c.getClass();
                        aVar = new a(i10, System.currentTimeMillis());
                        this.f16891r.put(a10, aVar);
                    }
                    max = (Math.max((spec.f27078k - aVar.f16895a) - 5, 0) * 30000) + aVar.f16896b;
                }
                long max2 = Math.max(spec.a(), max);
                this.f16890q.f5979c.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (spec.f27070b == g5.s.ENQUEUED) {
                    if (currentTimeMillis < max2) {
                        b bVar = this.f16884c;
                        if (bVar != null) {
                            HashMap hashMap = bVar.f16880d;
                            Runnable runnable = (Runnable) hashMap.remove(spec.f27069a);
                            g5.r rVar = bVar.f16878b;
                            if (runnable != null) {
                                rVar.b(runnable);
                            }
                            i5.a aVar2 = new i5.a(bVar, spec);
                            hashMap.put(spec.f27069a, aVar2);
                            rVar.a(aVar2, max2 - bVar.f16879c.d());
                        }
                    } else if (spec.b()) {
                        g5.d dVar = spec.f27077j;
                        if (dVar.f14599c) {
                            l.d().a(f16881w, "Ignoring " + spec + ". Requires device idle.");
                        } else if (dVar.a()) {
                            l.d().a(f16881w, "Ignoring " + spec + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(spec);
                            hashSet2.add(spec.f27069a);
                        }
                    } else if (!this.f16887f.a(v.a(spec))) {
                        l.d().a(f16881w, "Starting work for " + spec.f27069a);
                        x xVar = this.f16887f;
                        xVar.getClass();
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        w d5 = xVar.d(v.a(spec));
                        this.f16894v.b(d5);
                        this.f16889p.c(d5);
                    }
                }
            }
        }
        synchronized (this.f16886e) {
            if (!hashSet.isEmpty()) {
                l.d().a(f16881w, "Starting tracking for " + TextUtils.join(",", hashSet2));
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    s sVar = (s) it.next();
                    p5.l a11 = v.a(sVar);
                    if (!this.f16883b.containsKey(a11)) {
                        this.f16883b.put(a11, h.a(this.f16893t, sVar, this.u.a(), this));
                    }
                }
            }
        }
    }

    @Override // h5.d
    public final void e(@NonNull p5.l lVar, boolean z10) {
        o1 o1Var;
        w b9 = this.f16887f.b(lVar);
        if (b9 != null) {
            this.f16894v.a(b9);
        }
        synchronized (this.f16886e) {
            o1Var = (o1) this.f16883b.remove(lVar);
        }
        if (o1Var != null) {
            l.d().a(f16881w, "Stopping tracking for " + lVar);
            o1Var.cancel((CancellationException) null);
        }
        if (!z10) {
            synchronized (this.f16886e) {
                this.f16891r.remove(lVar);
            }
        }
    }
}
