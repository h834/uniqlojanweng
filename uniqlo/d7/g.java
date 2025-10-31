package d7;

import a2.p;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.h;
import com.bumptech.glide.load.engine.GlideException;
import h7.e;
import h7.k;
import i7.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import n6.m;
import n6.v;
import r6.l;

/* compiled from: SingleRequest.java */
/* loaded from: classes.dex */
public final class g<R> implements b, e7.g, f {
    public static final boolean C = Log.isLoggable("Request", 2);
    public boolean A;
    public final RuntimeException B;

    /* renamed from: a, reason: collision with root package name */
    public final String f11767a;

    /* renamed from: b, reason: collision with root package name */
    public final d.a f11768b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11769c;

    /* renamed from: d, reason: collision with root package name */
    public final d<R> f11770d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f11771e;

    /* renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.f f11772f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f11773g;
    public final Class<R> h;

    /* renamed from: i, reason: collision with root package name */
    public final d7.a<?> f11774i;

    /* renamed from: j, reason: collision with root package name */
    public final int f11775j;

    /* renamed from: k, reason: collision with root package name */
    public final int f11776k;

    /* renamed from: l, reason: collision with root package name */
    public final h f11777l;

    /* renamed from: m, reason: collision with root package name */
    public final e7.h<R> f11778m;

    /* renamed from: n, reason: collision with root package name */
    public final List<d<R>> f11779n;

    /* renamed from: o, reason: collision with root package name */
    public final f7.c<? super R> f11780o;

    /* renamed from: p, reason: collision with root package name */
    public final Executor f11781p;

    /* renamed from: q, reason: collision with root package name */
    public v<R> f11782q;

    /* renamed from: r, reason: collision with root package name */
    public m.d f11783r;

    /* renamed from: s, reason: collision with root package name */
    public long f11784s;

    /* renamed from: t, reason: collision with root package name */
    public volatile m f11785t;
    public a u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f11786v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f11787w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f11788x;

    /* renamed from: y, reason: collision with root package name */
    public int f11789y;

    /* renamed from: z, reason: collision with root package name */
    public int f11790z;

    /* compiled from: SingleRequest.java */
    /* loaded from: classes.dex */
    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public g(Context context, com.bumptech.glide.f fVar, @NonNull Object obj, Object obj2, Class cls, d7.a aVar, int i10, int i11, h hVar, e7.h hVar2, ArrayList arrayList, m mVar, f7.c cVar, e.a aVar2) {
        String str;
        if (C) {
            str = String.valueOf(hashCode());
        } else {
            str = null;
        }
        this.f11767a = str;
        this.f11768b = new d.a();
        this.f11769c = obj;
        this.f11771e = context;
        this.f11772f = fVar;
        this.f11773g = obj2;
        this.h = cls;
        this.f11774i = aVar;
        this.f11775j = i10;
        this.f11776k = i11;
        this.f11777l = hVar;
        this.f11778m = hVar2;
        this.f11770d = null;
        this.f11779n = arrayList;
        this.f11785t = mVar;
        this.f11780o = cVar;
        this.f11781p = aVar2;
        this.u = a.PENDING;
        if (this.B == null && fVar.h) {
            this.B = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // e7.g
    public final void a(int i10, int i11) {
        Object obj;
        int round;
        int i12 = i10;
        this.f11768b.a();
        Object obj2 = this.f11769c;
        synchronized (obj2) {
            try {
                boolean z10 = C;
                if (z10) {
                    k("Got onSizeReady in " + h7.f.a(this.f11784s));
                }
                if (this.u == a.WAITING_FOR_SIZE) {
                    a aVar = a.RUNNING;
                    this.u = aVar;
                    float f10 = this.f11774i.f11751b;
                    if (i12 != Integer.MIN_VALUE) {
                        i12 = Math.round(i12 * f10);
                    }
                    this.f11789y = i12;
                    if (i11 == Integer.MIN_VALUE) {
                        round = i11;
                    } else {
                        round = Math.round(f10 * i11);
                    }
                    this.f11790z = round;
                    if (z10) {
                        k("finished setup for calling load in " + h7.f.a(this.f11784s));
                    }
                    m mVar = this.f11785t;
                    com.bumptech.glide.f fVar = this.f11772f;
                    Object obj3 = this.f11773g;
                    d7.a<?> aVar2 = this.f11774i;
                    try {
                        obj = obj2;
                        try {
                            try {
                                this.f11783r = mVar.b(fVar, obj3, aVar2.f11761t, this.f11789y, this.f11790z, aVar2.A, this.h, this.f11777l, aVar2.f11752c, aVar2.f11766z, aVar2.u, aVar2.G, aVar2.f11765y, aVar2.f11758q, aVar2.E, aVar2.H, aVar2.F, this, this.f11781p);
                                if (this.u != aVar) {
                                    this.f11783r = null;
                                }
                                if (z10) {
                                    k("finished onSizeReady in " + h7.f.a(this.f11784s));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                while (true) {
                                    try {
                                        break;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj = obj2;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    @Override // d7.b
    public final void b() {
        synchronized (this.f11769c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    @Override // d7.b
    public final boolean c() {
        boolean z10;
        synchronized (this.f11769c) {
            if (this.u == a.CLEARED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // d7.b
    public final void clear() {
        synchronized (this.f11769c) {
            if (!this.A) {
                this.f11768b.a();
                a aVar = this.u;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                f();
                v<R> vVar = this.f11782q;
                if (vVar != null) {
                    this.f11782q = null;
                } else {
                    vVar = null;
                }
                this.f11778m.j(g());
                this.u = aVar2;
                if (vVar != null) {
                    this.f11785t.getClass();
                    m.e(vVar);
                    return;
                }
                return;
            }
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // d7.b
    public final void d() {
        int i10;
        int i11;
        synchronized (this.f11769c) {
            if (!this.A) {
                this.f11768b.a();
                int i12 = h7.f.f15608b;
                this.f11784s = SystemClock.elapsedRealtimeNanos();
                if (this.f11773g == null) {
                    if (k.g(this.f11775j, this.f11776k)) {
                        this.f11789y = this.f11775j;
                        this.f11790z = this.f11776k;
                    }
                    if (this.f11788x == null) {
                        d7.a<?> aVar = this.f11774i;
                        Drawable drawable = aVar.f11763w;
                        this.f11788x = drawable;
                        if (drawable == null && (i11 = aVar.f11764x) > 0) {
                            this.f11788x = j(i11);
                        }
                    }
                    if (this.f11788x == null) {
                        i10 = 5;
                    } else {
                        i10 = 3;
                    }
                    l(new GlideException("Received null model"), i10);
                    return;
                }
                a aVar2 = this.u;
                a aVar3 = a.RUNNING;
                if (aVar2 != aVar3) {
                    if (aVar2 == a.COMPLETE) {
                        m(k6.a.MEMORY_CACHE, this.f11782q);
                        return;
                    }
                    a aVar4 = a.WAITING_FOR_SIZE;
                    this.u = aVar4;
                    if (k.g(this.f11775j, this.f11776k)) {
                        a(this.f11775j, this.f11776k);
                    } else {
                        this.f11778m.e(this);
                    }
                    a aVar5 = this.u;
                    if (aVar5 == aVar3 || aVar5 == aVar4) {
                        this.f11778m.h(g());
                    }
                    if (C) {
                        k("finished run method in " + h7.f.a(this.f11784s));
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // d7.b
    public final boolean e() {
        boolean z10;
        synchronized (this.f11769c) {
            if (this.u == a.COMPLETE) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public final void f() {
        if (!this.A) {
            this.f11768b.a();
            this.f11778m.b(this);
            m.d dVar = this.f11783r;
            if (dVar != null) {
                synchronized (m.this) {
                    dVar.f24206a.g(dVar.f24207b);
                }
                this.f11783r = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
    }

    public final Drawable g() {
        int i10;
        if (this.f11787w == null) {
            d7.a<?> aVar = this.f11774i;
            Drawable drawable = aVar.f11756i;
            this.f11787w = drawable;
            if (drawable == null && (i10 = aVar.f11757p) > 0) {
                this.f11787w = j(i10);
            }
        }
        return this.f11787w;
    }

    public final boolean h(b bVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        d7.a<?> aVar;
        h hVar;
        int i12;
        int i13;
        int i14;
        Object obj2;
        Class<R> cls2;
        d7.a<?> aVar2;
        h hVar2;
        int i15;
        boolean equals;
        if (!(bVar instanceof g)) {
            return false;
        }
        synchronized (this.f11769c) {
            i10 = this.f11775j;
            i11 = this.f11776k;
            obj = this.f11773g;
            cls = this.h;
            aVar = this.f11774i;
            hVar = this.f11777l;
            List<d<R>> list = this.f11779n;
            if (list != null) {
                i12 = list.size();
            } else {
                i12 = 0;
            }
        }
        g gVar = (g) bVar;
        synchronized (gVar.f11769c) {
            i13 = gVar.f11775j;
            i14 = gVar.f11776k;
            obj2 = gVar.f11773g;
            cls2 = gVar.h;
            aVar2 = gVar.f11774i;
            hVar2 = gVar.f11777l;
            List<d<R>> list2 = gVar.f11779n;
            if (list2 != null) {
                i15 = list2.size();
            } else {
                i15 = 0;
            }
        }
        if (i10 == i13 && i11 == i14) {
            char[] cArr = k.f15616a;
            if (obj == null) {
                if (obj2 == null) {
                    equals = true;
                } else {
                    equals = false;
                }
            } else if (obj instanceof l) {
                equals = ((l) obj).a();
            } else {
                equals = obj.equals(obj2);
            }
            if (equals && cls.equals(cls2) && aVar.equals(aVar2) && hVar == hVar2 && i12 == i15) {
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        return true;
    }

    @Override // d7.b
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f11769c) {
            a aVar = this.u;
            if (aVar != a.RUNNING && aVar != a.WAITING_FOR_SIZE) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    public final Drawable j(int i10) {
        Resources.Theme theme = this.f11774i.C;
        if (theme == null) {
            theme = this.f11771e.getTheme();
        }
        com.bumptech.glide.f fVar = this.f11772f;
        return w6.a.a(fVar, fVar, i10, theme);
    }

    public final void k(String str) {
        StringBuilder m4 = p.m(str, " this: ");
        m4.append(this.f11767a);
        Log.v("Request", m4.toString());
    }

    public final void l(GlideException glideException, int i10) {
        int i11;
        int i12;
        this.f11768b.a();
        synchronized (this.f11769c) {
            glideException.getClass();
            int i13 = this.f11772f.f7895i;
            if (i13 <= i10) {
                Log.w("Glide", "Load failed for " + this.f11773g + " with size [" + this.f11789y + "x" + this.f11790z + "]", glideException);
                if (i13 <= 4) {
                    glideException.e();
                }
            }
            Drawable drawable = null;
            this.f11783r = null;
            this.u = a.FAILED;
            this.A = true;
            try {
                List<d<R>> list = this.f11779n;
                if (list != null) {
                    for (d<R> dVar : list) {
                        i();
                        dVar.a(glideException);
                    }
                }
                d<R> dVar2 = this.f11770d;
                if (dVar2 != null) {
                    i();
                    dVar2.a(glideException);
                }
                if (this.f11773g == null) {
                    if (this.f11788x == null) {
                        d7.a<?> aVar = this.f11774i;
                        Drawable drawable2 = aVar.f11763w;
                        this.f11788x = drawable2;
                        if (drawable2 == null && (i12 = aVar.f11764x) > 0) {
                            this.f11788x = j(i12);
                        }
                    }
                    drawable = this.f11788x;
                }
                if (drawable == null) {
                    if (this.f11786v == null) {
                        d7.a<?> aVar2 = this.f11774i;
                        Drawable drawable3 = aVar2.f11754e;
                        this.f11786v = drawable3;
                        if (drawable3 == null && (i11 = aVar2.f11755f) > 0) {
                            this.f11786v = j(i11);
                        }
                    }
                    drawable = this.f11786v;
                }
                if (drawable == null) {
                    drawable = g();
                }
                this.f11778m.f(drawable);
            } finally {
                this.A = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(k6.a aVar, v vVar) {
        Object obj;
        String str;
        this.f11768b.a();
        v vVar2 = null;
        try {
            try {
                synchronized (this.f11769c) {
                    try {
                        this.f11783r = null;
                        if (vVar == null) {
                            l(new GlideException("Expected to receive a Resource<R> with an object of " + this.h + " inside, but instead got null."), 5);
                            return;
                        }
                        Object obj2 = vVar.get();
                        if (obj2 != null && this.h.isAssignableFrom(obj2.getClass())) {
                            n(vVar, obj2, aVar);
                            return;
                        }
                        this.f11782q = null;
                        StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                        sb2.append(this.h);
                        sb2.append(" but instead got ");
                        if (obj2 != null) {
                            obj = obj2.getClass();
                        } else {
                            obj = "";
                        }
                        sb2.append(obj);
                        sb2.append("{");
                        sb2.append(obj2);
                        sb2.append("} inside Resource{");
                        sb2.append(vVar);
                        sb2.append("}.");
                        if (obj2 != null) {
                            str = "";
                        } else {
                            str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                        }
                        sb2.append(str);
                        l(new GlideException(sb2.toString()), 5);
                        this.f11785t.getClass();
                        m.e(vVar);
                    } catch (Throwable th2) {
                        th = th2;
                        vVar = null;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                            vVar2 = vVar;
                            if (vVar2 != null) {
                                this.f11785t.getClass();
                                m.e(vVar2);
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void n(v<R> vVar, R r10, k6.a aVar) {
        boolean i10 = i();
        this.u = a.COMPLETE;
        this.f11782q = vVar;
        if (this.f11772f.f7895i <= 3) {
            Log.d("Glide", "Finished loading " + r10.getClass().getSimpleName() + " from " + aVar + " for " + this.f11773g + " with size [" + this.f11789y + "x" + this.f11790z + "] in " + h7.f.a(this.f11784s) + " ms");
        }
        this.A = true;
        try {
            List<d<R>> list = this.f11779n;
            if (list != null) {
                Iterator<d<R>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().b(r10);
                }
            }
            d<R> dVar = this.f11770d;
            if (dVar != null) {
                dVar.b(r10);
            }
            this.f11778m.d(r10, this.f11780o.a(aVar, i10));
        } finally {
            this.A = false;
        }
    }
}
