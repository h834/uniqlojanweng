package n6;

import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l6.d;
import n6.h;
import n6.m;
import r6.o;

/* compiled from: ResourceCacheGenerator.java */
/* loaded from: classes.dex */
public final class w implements h, d.a<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final h.a f24258a;

    /* renamed from: b, reason: collision with root package name */
    public final i<?> f24259b;

    /* renamed from: c, reason: collision with root package name */
    public int f24260c;

    /* renamed from: d, reason: collision with root package name */
    public int f24261d = -1;

    /* renamed from: e, reason: collision with root package name */
    public k6.e f24262e;

    /* renamed from: f, reason: collision with root package name */
    public List<r6.o<File, ?>> f24263f;

    /* renamed from: i, reason: collision with root package name */
    public int f24264i;

    /* renamed from: p, reason: collision with root package name */
    public volatile o.a<?> f24265p;

    /* renamed from: q, reason: collision with root package name */
    public File f24266q;

    /* renamed from: r, reason: collision with root package name */
    public x f24267r;

    public w(i<?> iVar, h.a aVar) {
        this.f24259b = iVar;
        this.f24258a = aVar;
    }

    @Override // n6.h
    public final boolean a() {
        List<Class<?>> orDefault;
        boolean z10;
        boolean z11;
        boolean z12;
        ArrayList d5;
        ArrayList a10 = this.f24259b.a();
        if (a10.isEmpty()) {
            return false;
        }
        i<?> iVar = this.f24259b;
        Registry registry = iVar.f24133c.f7889b;
        Class<?> cls = iVar.f24134d.getClass();
        Class<?> cls2 = iVar.f24137g;
        Class<?> cls3 = iVar.f24140k;
        c7.d dVar = registry.h;
        h7.i andSet = dVar.f7213a.getAndSet(null);
        if (andSet == null) {
            andSet = new h7.i(cls, cls2, cls3);
        } else {
            andSet.f15613a = cls;
            andSet.f15614b = cls2;
            andSet.f15615c = cls3;
        }
        synchronized (dVar.f7214b) {
            orDefault = dVar.f7214b.getOrDefault(andSet, null);
        }
        dVar.f7213a.set(andSet);
        List<Class<?>> list = orDefault;
        if (orDefault == null) {
            ArrayList arrayList = new ArrayList();
            r6.q qVar = registry.f7853a;
            synchronized (qVar) {
                d5 = qVar.f29082a.d(cls);
            }
            Iterator it = d5.iterator();
            while (it.hasNext()) {
                Iterator it2 = registry.f7855c.b((Class) it.next(), cls2).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    if (!registry.f7858f.a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            c7.d dVar2 = registry.h;
            List<Class<?>> unmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (dVar2.f7214b) {
                dVar2.f7214b.put(new h7.i(cls, cls2, cls3), unmodifiableList);
            }
            list = arrayList;
        }
        if (list.isEmpty()) {
            if (File.class.equals(this.f24259b.f24140k)) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f24259b.f24134d.getClass() + " to " + this.f24259b.f24140k);
        }
        while (true) {
            List<r6.o<File, ?>> list2 = this.f24263f;
            if (list2 != null) {
                if (this.f24264i < list2.size()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f24265p = null;
                    boolean z13 = false;
                    while (!z13) {
                        if (this.f24264i < this.f24263f.size()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            break;
                        }
                        List<r6.o<File, ?>> list3 = this.f24263f;
                        int i10 = this.f24264i;
                        this.f24264i = i10 + 1;
                        r6.o<File, ?> oVar = list3.get(i10);
                        File file = this.f24266q;
                        i<?> iVar2 = this.f24259b;
                        this.f24265p = oVar.a(file, iVar2.f24135e, iVar2.f24136f, iVar2.f24138i);
                        if (this.f24265p != null) {
                            if (this.f24259b.c(this.f24265p.f29081c.a()) != null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                this.f24265p.f29081c.c(this.f24259b.f24144o, this);
                                z13 = true;
                            }
                        }
                    }
                    return z13;
                }
            }
            int i11 = this.f24261d + 1;
            this.f24261d = i11;
            if (i11 >= list.size()) {
                int i12 = this.f24260c + 1;
                this.f24260c = i12;
                if (i12 >= a10.size()) {
                    return false;
                }
                this.f24261d = 0;
            }
            k6.e eVar = (k6.e) a10.get(this.f24260c);
            Class<?> cls5 = list.get(this.f24261d);
            k6.k<Z> e10 = this.f24259b.e(cls5);
            i<?> iVar3 = this.f24259b;
            this.f24267r = new x(iVar3.f24133c.f7888a, eVar, iVar3.f24143n, iVar3.f24135e, iVar3.f24136f, e10, cls5, iVar3.f24138i);
            File b9 = ((m.c) iVar3.h).a().b(this.f24267r);
            this.f24266q = b9;
            if (b9 != null) {
                this.f24262e = eVar;
                this.f24263f = this.f24259b.f24133c.f7889b.e(b9);
                this.f24264i = 0;
            }
        }
    }

    @Override // n6.h
    public final void cancel() {
        o.a<?> aVar = this.f24265p;
        if (aVar != null) {
            aVar.f29081c.cancel();
        }
    }

    @Override // l6.d.a
    public final void d(@NonNull Exception exc) {
        this.f24258a.d(this.f24267r, exc, this.f24265p.f29081c, k6.a.RESOURCE_DISK_CACHE);
    }

    @Override // l6.d.a
    public final void f(Object obj) {
        this.f24258a.e(this.f24262e, obj, this.f24265p.f29081c, k6.a.RESOURCE_DISK_CACHE, this.f24267r);
    }
}
