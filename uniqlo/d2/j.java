package d2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.h;
import d2.j;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: ListenerSet.java */
/* loaded from: classes.dex */
public final class j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final d2.b f11314a;

    /* renamed from: b, reason: collision with root package name */
    public final g f11315b;

    /* renamed from: c, reason: collision with root package name */
    public final b<T> f11316c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet<c<T>> f11317d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque<Runnable> f11318e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque<Runnable> f11319f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f11320g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f11321i;

    /* compiled from: ListenerSet.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        void invoke(T t7);
    }

    /* compiled from: ListenerSet.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void i(T t7, androidx.media3.common.h hVar);
    }

    /* compiled from: ListenerSet.java */
    /* loaded from: classes.dex */
    public static final class c<T> {

        /* renamed from: a, reason: collision with root package name */
        public final T f11322a;

        /* renamed from: b, reason: collision with root package name */
        public h.a f11323b = new h.a();

        /* renamed from: c, reason: collision with root package name */
        public boolean f11324c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f11325d;

        public c(T t7) {
            this.f11322a = t7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                return this.f11322a.equals(((c) obj).f11322a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f11322a.hashCode();
        }
    }

    public j(Looper looper, d2.b bVar, b<T> bVar2) {
        this(new CopyOnWriteArraySet(), looper, bVar, bVar2);
    }

    public final void a(T t7) {
        t7.getClass();
        synchronized (this.f11320g) {
            if (this.h) {
                return;
            }
            this.f11317d.add(new c<>(t7));
        }
    }

    public final void b() {
        f();
        ArrayDeque<Runnable> arrayDeque = this.f11319f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        g gVar = this.f11315b;
        if (!gVar.a()) {
            gVar.h(gVar.d(0));
        }
        ArrayDeque<Runnable> arrayDeque2 = this.f11318e;
        boolean z10 = !arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (z10) {
            return;
        }
        while (!arrayDeque2.isEmpty()) {
            arrayDeque2.peekFirst().run();
            arrayDeque2.removeFirst();
        }
    }

    public final void c(int i10, a<T> aVar) {
        f();
        this.f11319f.add(new i(new CopyOnWriteArraySet(this.f11317d), i10, 0, aVar));
    }

    public final void d() {
        f();
        synchronized (this.f11320g) {
            this.h = true;
        }
        Iterator<c<T>> it = this.f11317d.iterator();
        while (it.hasNext()) {
            c<T> next = it.next();
            b<T> bVar = this.f11316c;
            next.f11325d = true;
            if (next.f11324c) {
                next.f11324c = false;
                bVar.i(next.f11322a, next.f11323b.b());
            }
        }
        this.f11317d.clear();
    }

    public final void e(int i10, a<T> aVar) {
        c(i10, aVar);
        b();
    }

    public final void f() {
        boolean z10;
        if (!this.f11321i) {
            return;
        }
        if (Thread.currentThread() == this.f11315b.k().getThread()) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
    }

    public j(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, d2.b bVar, b<T> bVar2) {
        this.f11314a = bVar;
        this.f11317d = copyOnWriteArraySet;
        this.f11316c = bVar2;
        this.f11320g = new Object();
        this.f11318e = new ArrayDeque<>();
        this.f11319f = new ArrayDeque<>();
        this.f11315b = bVar.b(looper, new Handler.Callback() { // from class: d2.h
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                j jVar = j.this;
                Iterator it = jVar.f11317d.iterator();
                while (it.hasNext()) {
                    j.c cVar = (j.c) it.next();
                    if (!cVar.f11325d && cVar.f11324c) {
                        androidx.media3.common.h b9 = cVar.f11323b.b();
                        cVar.f11323b = new h.a();
                        cVar.f11324c = false;
                        jVar.f11316c.i(cVar.f11322a, b9);
                    }
                    if (jVar.f11315b.a()) {
                        return true;
                    }
                }
                return true;
            }
        });
        this.f11321i = true;
    }
}
