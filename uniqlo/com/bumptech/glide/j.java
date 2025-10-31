package com.bumptech.glide;

import a7.c;
import a7.m;
import a7.n;
import a7.p;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import n6.l;

/* compiled from: RequestManager.java */
/* loaded from: classes.dex */
public class j implements ComponentCallbacks2, a7.i {

    /* renamed from: t, reason: collision with root package name */
    public static final d7.e f7899t = new d7.e().e(Bitmap.class).m();
    public static final d7.e u = new d7.e().e(y6.c.class).m();

    /* renamed from: a, reason: collision with root package name */
    public final c f7900a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f7901b;

    /* renamed from: c, reason: collision with root package name */
    public final a7.h f7902c;

    /* renamed from: d, reason: collision with root package name */
    public final n f7903d;

    /* renamed from: e, reason: collision with root package name */
    public final m f7904e;

    /* renamed from: f, reason: collision with root package name */
    public final p f7905f;

    /* renamed from: i, reason: collision with root package name */
    public final a f7906i;

    /* renamed from: p, reason: collision with root package name */
    public final Handler f7907p;

    /* renamed from: q, reason: collision with root package name */
    public final a7.c f7908q;

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList<d7.d<Object>> f7909r;

    /* renamed from: s, reason: collision with root package name */
    public d7.e f7910s;

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            jVar.f7902c.a(jVar);
        }
    }

    /* compiled from: RequestManager.java */
    /* loaded from: classes.dex */
    public class b implements c.a {

        /* renamed from: a, reason: collision with root package name */
        public final n f7912a;

        public b(@NonNull n nVar) {
            this.f7912a = nVar;
        }
    }

    static {
        new d7.e().f(l.f24183c).v(h.LOW).z(true);
    }

    public j(@NonNull c cVar, @NonNull a7.h hVar, @NonNull m mVar, @NonNull Context context) {
        boolean z10;
        a7.c jVar;
        d7.e eVar;
        String str;
        n nVar = new n();
        a7.d dVar = cVar.f7870i;
        this.f7905f = new p();
        a aVar = new a();
        this.f7906i = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f7907p = handler;
        this.f7900a = cVar;
        this.f7902c = hVar;
        this.f7904e = mVar;
        this.f7903d = nVar;
        this.f7901b = context;
        Context applicationContext = context.getApplicationContext();
        b bVar = new b(nVar);
        ((a7.f) dVar).getClass();
        if (j0.a.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            if (z10) {
                str = "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor";
            } else {
                str = "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor";
            }
            Log.d("ConnectivityMonitor", str);
        }
        if (z10) {
            jVar = new a7.e(applicationContext, bVar);
        } else {
            jVar = new a7.j();
        }
        this.f7908q = jVar;
        if (h7.k.f()) {
            handler.post(aVar);
        } else {
            hVar.a(this);
        }
        hVar.a(jVar);
        this.f7909r = new CopyOnWriteArrayList<>(cVar.f7866c.f7892e);
        f fVar = cVar.f7866c;
        synchronized (fVar) {
            if (fVar.f7896j == null) {
                fVar.f7896j = fVar.f7891d.build().m();
            }
            eVar = fVar.f7896j;
        }
        t(eVar);
        synchronized (cVar.f7871p) {
            if (!cVar.f7871p.contains(this)) {
                cVar.f7871p.add(this);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    @Override // a7.i
    public final synchronized void a() {
        s();
        this.f7905f.a();
    }

    @Override // a7.i
    public final synchronized void c() {
        this.f7905f.c();
        Iterator it = h7.k.d(this.f7905f.f384a).iterator();
        while (it.hasNext()) {
            o((e7.h) it.next());
        }
        this.f7905f.f384a.clear();
        n nVar = this.f7903d;
        Iterator it2 = h7.k.d(nVar.f375a).iterator();
        while (it2.hasNext()) {
            nVar.a((d7.b) it2.next());
        }
        nVar.f376b.clear();
        this.f7902c.b(this);
        this.f7902c.b(this.f7908q);
        this.f7907p.removeCallbacks(this.f7906i);
        this.f7900a.d(this);
    }

    @Override // a7.i
    public final synchronized void g() {
        r();
        this.f7905f.g();
    }

    @NonNull
    public <ResourceType> i<ResourceType> l(@NonNull Class<ResourceType> cls) {
        return new i<>(this.f7900a, this, cls, this.f7901b);
    }

    @NonNull
    public i<Bitmap> m() {
        return l(Bitmap.class).b(f7899t);
    }

    @NonNull
    public i<Drawable> n() {
        return l(Drawable.class);
    }

    public final void o(e7.h<?> hVar) {
        boolean z10;
        if (hVar == null) {
            return;
        }
        boolean u10 = u(hVar);
        d7.b i10 = hVar.i();
        if (!u10) {
            c cVar = this.f7900a;
            synchronized (cVar.f7871p) {
                Iterator it = cVar.f7871p.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((j) it.next()).u(hVar)) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
            }
            if (!z10 && i10 != null) {
                hVar.k(null);
                i10.clear();
            }
        }
    }

    @NonNull
    public i<Drawable> p(String str) {
        return n().N(str);
    }

    @NonNull
    public i q(r6.g gVar) {
        return n().M(gVar);
    }

    public final synchronized void r() {
        n nVar = this.f7903d;
        nVar.f377c = true;
        Iterator it = h7.k.d(nVar.f375a).iterator();
        while (it.hasNext()) {
            d7.b bVar = (d7.b) it.next();
            if (bVar.isRunning()) {
                bVar.b();
                nVar.f376b.add(bVar);
            }
        }
    }

    public final synchronized void s() {
        n nVar = this.f7903d;
        nVar.f377c = false;
        Iterator it = h7.k.d(nVar.f375a).iterator();
        while (it.hasNext()) {
            d7.b bVar = (d7.b) it.next();
            if (!bVar.e() && !bVar.isRunning()) {
                bVar.d();
            }
        }
        nVar.f376b.clear();
    }

    public synchronized void t(@NonNull d7.e eVar) {
        this.f7910s = eVar.d().c();
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f7903d + ", treeNode=" + this.f7904e + "}";
    }

    public final synchronized boolean u(@NonNull e7.h<?> hVar) {
        d7.b i10 = hVar.i();
        if (i10 == null) {
            return true;
        }
        if (this.f7903d.a(i10)) {
            this.f7905f.f384a.remove(hVar);
            hVar.k(null);
            return true;
        }
        return false;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
    }
}
