package androidx.lifecycle;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.n;
import androidx.lifecycle.k;
import java.util.Map;
import p.b;

/* compiled from: LiveData.java */
/* loaded from: classes.dex */
public abstract class w<T> {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f3775k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f3776a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final p.b<y<? super T>, w<T>.d> f3777b = new p.b<>();

    /* renamed from: c, reason: collision with root package name */
    public int f3778c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3779d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f3780e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f3781f;

    /* renamed from: g, reason: collision with root package name */
    public int f3782g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3783i;

    /* renamed from: j, reason: collision with root package name */
    public final a f3784j;

    /* compiled from: LiveData.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            synchronized (w.this.f3776a) {
                obj = w.this.f3781f;
                w.this.f3781f = w.f3775k;
            }
            w.this.h(obj);
        }
    }

    /* compiled from: LiveData.java */
    /* loaded from: classes.dex */
    public class b extends w<T>.d {
        public b(x xVar, n.d dVar) {
            super(dVar);
        }

        @Override // androidx.lifecycle.w.d
        public final boolean g() {
            return true;
        }
    }

    /* compiled from: LiveData.java */
    /* loaded from: classes.dex */
    public class c extends w<T>.d implements p {

        /* renamed from: e, reason: collision with root package name */
        @NonNull
        public final r f3786e;

        public c(@NonNull r rVar, y<? super T> yVar) {
            super(yVar);
            this.f3786e = rVar;
        }

        @Override // androidx.lifecycle.w.d
        public final void d() {
            this.f3786e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.w.d
        public final boolean e(r rVar) {
            if (this.f3786e == rVar) {
                return true;
            }
            return false;
        }

        @Override // androidx.lifecycle.p
        public final void f(@NonNull r rVar, @NonNull k.a aVar) {
            r rVar2 = this.f3786e;
            k.b b9 = rVar2.getLifecycle().b();
            if (b9 == k.b.DESTROYED) {
                w.this.g(this.f3788a);
                return;
            }
            k.b bVar = null;
            while (bVar != b9) {
                a(g());
                bVar = b9;
                b9 = rVar2.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.w.d
        public final boolean g() {
            return this.f3786e.getLifecycle().b().isAtLeast(k.b.STARTED);
        }
    }

    public w() {
        Object obj = f3775k;
        this.f3781f = obj;
        this.f3784j = new a();
        this.f3780e = obj;
        this.f3782g = -1;
    }

    public static void a(String str) {
        boolean z10;
        o.c.a().f25525a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
        } else {
            throw new IllegalStateException(a0.f.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(w<T>.d dVar) {
        if (!dVar.f3789b) {
            return;
        }
        if (!dVar.g()) {
            dVar.a(false);
            return;
        }
        int i10 = dVar.f3790c;
        int i11 = this.f3782g;
        if (i10 >= i11) {
            return;
        }
        dVar.f3790c = i11;
        dVar.f3788a.b((Object) this.f3780e);
    }

    public final void c(w<T>.d dVar) {
        if (this.h) {
            this.f3783i = true;
            return;
        }
        this.h = true;
        do {
            this.f3783i = false;
            if (dVar != null) {
                b(dVar);
                dVar = null;
            } else {
                p.b<y<? super T>, w<T>.d> bVar = this.f3777b;
                bVar.getClass();
                b.d dVar2 = new b.d();
                bVar.f26940c.put(dVar2, Boolean.FALSE);
                while (dVar2.hasNext()) {
                    b((d) ((Map.Entry) dVar2.next()).getValue());
                    if (this.f3783i) {
                        break;
                    }
                }
            }
        } while (this.f3783i);
        this.h = false;
    }

    public final void d(@NonNull r rVar, @NonNull y<? super T> yVar) {
        a("observe");
        if (rVar.getLifecycle().b() == k.b.DESTROYED) {
            return;
        }
        c cVar = new c(rVar, yVar);
        w<T>.d h = this.f3777b.h(yVar, cVar);
        if (h != null && !h.e(rVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (h != null) {
            return;
        }
        rVar.getLifecycle().a(cVar);
    }

    public void g(@NonNull y<? super T> yVar) {
        a("removeObserver");
        w<T>.d i10 = this.f3777b.i(yVar);
        if (i10 == null) {
            return;
        }
        i10.d();
        i10.a(false);
    }

    public void h(T t7) {
        a("setValue");
        this.f3782g++;
        this.f3780e = t7;
        c(null);
    }

    /* compiled from: LiveData.java */
    /* loaded from: classes.dex */
    public abstract class d {

        /* renamed from: a, reason: collision with root package name */
        public final y<? super T> f3788a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f3789b;

        /* renamed from: c, reason: collision with root package name */
        public int f3790c = -1;

        public d(y<? super T> yVar) {
            this.f3788a = yVar;
        }

        public final void a(boolean z10) {
            int i10;
            boolean z11;
            boolean z12;
            if (z10 == this.f3789b) {
                return;
            }
            this.f3789b = z10;
            if (z10) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            w wVar = w.this;
            int i11 = wVar.f3778c;
            wVar.f3778c = i10 + i11;
            if (!wVar.f3779d) {
                wVar.f3779d = true;
                while (true) {
                    try {
                        int i12 = wVar.f3778c;
                        if (i11 == i12) {
                            break;
                        }
                        if (i11 == 0 && i12 > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i11 > 0 && i12 == 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z11) {
                            wVar.e();
                        } else if (z12) {
                            wVar.f();
                        }
                        i11 = i12;
                    } finally {
                        wVar.f3779d = false;
                    }
                }
            }
            if (this.f3789b) {
                wVar.c(this);
            }
        }

        public boolean e(r rVar) {
            return false;
        }

        public abstract boolean g();

        public void d() {
        }
    }

    public void e() {
    }

    public void f() {
    }
}
