package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import i2.i0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: BaseMediaSource.java */
/* loaded from: classes.dex */
public abstract class a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<i.c> f4994a = new ArrayList<>(1);

    /* renamed from: b, reason: collision with root package name */
    public final HashSet<i.c> f4995b = new HashSet<>(1);

    /* renamed from: c, reason: collision with root package name */
    public final j.a f4996c = new j.a();

    /* renamed from: d, reason: collision with root package name */
    public final b.a f4997d = new b.a();

    /* renamed from: e, reason: collision with root package name */
    public Looper f4998e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.media3.common.t f4999f;

    /* renamed from: i, reason: collision with root package name */
    public i0 f5000i;

    @Override // androidx.media3.exoplayer.source.i
    public final void a(Handler handler, j jVar) {
        j.a aVar = this.f4996c;
        aVar.getClass();
        aVar.f5060c.add(new j.a.C0051a(handler, jVar));
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void b(i.c cVar) {
        this.f4998e.getClass();
        HashSet<i.c> hashSet = this.f4995b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(cVar);
        if (isEmpty) {
            r();
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void d(j jVar) {
        CopyOnWriteArrayList<j.a.C0051a> copyOnWriteArrayList = this.f4996c.f5060c;
        Iterator<j.a.C0051a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            j.a.C0051a next = it.next();
            if (next.f5063b == jVar) {
                copyOnWriteArrayList.remove(next);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void e(i.c cVar) {
        ArrayList<i.c> arrayList = this.f4994a;
        arrayList.remove(cVar);
        if (arrayList.isEmpty()) {
            this.f4998e = null;
            this.f4999f = null;
            this.f5000i = null;
            this.f4995b.clear();
            w();
            return;
        }
        f(cVar);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void f(i.c cVar) {
        HashSet<i.c> hashSet = this.f4995b;
        boolean z10 = !hashSet.isEmpty();
        hashSet.remove(cVar);
        if (z10 && hashSet.isEmpty()) {
            q();
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void l(Handler handler, androidx.media3.exoplayer.drm.b bVar) {
        b.a aVar = this.f4997d;
        aVar.getClass();
        aVar.f4655c.add(new b.a.C0044a(handler, bVar));
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void m(androidx.media3.exoplayer.drm.b bVar) {
        CopyOnWriteArrayList<b.a.C0044a> copyOnWriteArrayList = this.f4997d.f4655c;
        Iterator<b.a.C0044a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            b.a.C0044a next = it.next();
            if (next.f4657b == bVar) {
                copyOnWriteArrayList.remove(next);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void o(i.c cVar, e2.i iVar, i0 i0Var) {
        boolean z10;
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f4998e;
        if (looper != null && looper != myLooper) {
            z10 = false;
        } else {
            z10 = true;
        }
        ac.g.c(z10);
        this.f5000i = i0Var;
        androidx.media3.common.t tVar = this.f4999f;
        this.f4994a.add(cVar);
        if (this.f4998e == null) {
            this.f4998e = myLooper;
            this.f4995b.add(cVar);
            t(iVar);
        } else if (tVar != null) {
            b(cVar);
            cVar.a(this, tVar);
        }
    }

    public final j.a p(i.b bVar) {
        return new j.a(this.f4996c.f5060c, 0, bVar, 0L);
    }

    public abstract void t(e2.i iVar);

    public final void u(androidx.media3.common.t tVar) {
        this.f4999f = tVar;
        Iterator<i.c> it = this.f4994a.iterator();
        while (it.hasNext()) {
            it.next().a(this, tVar);
        }
    }

    public abstract void w();

    public void q() {
    }

    public void r() {
    }
}
