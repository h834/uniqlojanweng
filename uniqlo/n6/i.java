package n6;

import c7.a;
import c7.e;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n6.j;
import r6.o;
import z6.f;

/* compiled from: DecodeHelper.java */
/* loaded from: classes.dex */
public final class i<Transcode> {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f24131a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f24132b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.f f24133c;

    /* renamed from: d, reason: collision with root package name */
    public Object f24134d;

    /* renamed from: e, reason: collision with root package name */
    public int f24135e;

    /* renamed from: f, reason: collision with root package name */
    public int f24136f;

    /* renamed from: g, reason: collision with root package name */
    public Class<?> f24137g;
    public j.e h;

    /* renamed from: i, reason: collision with root package name */
    public k6.g f24138i;

    /* renamed from: j, reason: collision with root package name */
    public Map<Class<?>, k6.k<?>> f24139j;

    /* renamed from: k, reason: collision with root package name */
    public Class<Transcode> f24140k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24141l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24142m;

    /* renamed from: n, reason: collision with root package name */
    public k6.e f24143n;

    /* renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.h f24144o;

    /* renamed from: p, reason: collision with root package name */
    public l f24145p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f24146q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f24147r;

    public final ArrayList a() {
        boolean z10 = this.f24142m;
        ArrayList arrayList = this.f24132b;
        if (!z10) {
            this.f24142m = true;
            arrayList.clear();
            ArrayList b9 = b();
            int size = b9.size();
            for (int i10 = 0; i10 < size; i10++) {
                o.a aVar = (o.a) b9.get(i10);
                if (!arrayList.contains(aVar.f29079a)) {
                    arrayList.add(aVar.f29079a);
                }
                int i11 = 0;
                while (true) {
                    List<k6.e> list = aVar.f29080b;
                    if (i11 < list.size()) {
                        if (!arrayList.contains(list.get(i11))) {
                            arrayList.add(list.get(i11));
                        }
                        i11++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z10 = this.f24141l;
        ArrayList arrayList = this.f24131a;
        if (!z10) {
            this.f24141l = true;
            arrayList.clear();
            List e10 = this.f24133c.f7889b.e(this.f24134d);
            int size = e10.size();
            for (int i10 = 0; i10 < size; i10++) {
                o.a a10 = ((r6.o) e10.get(i10)).a(this.f24134d, this.f24135e, this.f24136f, this.f24138i);
                if (a10 != null) {
                    arrayList.add(a10);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <Data> t<Data, ?, Transcode> c(Class<Data> cls) {
        t<Data, ?, Transcode> tVar;
        t<Data, ?, Transcode> tVar2;
        Object obj;
        ArrayList arrayList;
        boolean z10;
        z6.e eVar;
        boolean z11;
        Registry registry = this.f24133c.f7889b;
        Class<?> cls2 = this.f24137g;
        Class cls3 = (Class<Transcode>) this.f24140k;
        c7.c cVar = registry.f7860i;
        h7.i andSet = cVar.f7212b.getAndSet(null);
        if (andSet == null) {
            andSet = new h7.i();
        }
        andSet.f15613a = cls;
        andSet.f15614b = cls2;
        andSet.f15615c = cls3;
        synchronized (cVar.f7211a) {
            tVar = (t) cVar.f7211a.getOrDefault(andSet, null);
        }
        cVar.f7212b.set(andSet);
        registry.f7860i.getClass();
        if (c7.c.f7210c.equals(tVar)) {
            return null;
        }
        if (tVar == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = registry.f7855c.b(cls, cls2).iterator();
            while (it.hasNext()) {
                Class<?> cls4 = (Class) it.next();
                Iterator it2 = registry.f7858f.a(cls4, cls3).iterator();
                while (it2.hasNext()) {
                    Class cls5 = (Class) it2.next();
                    c7.e eVar2 = registry.f7855c;
                    synchronized (eVar2) {
                        arrayList = new ArrayList();
                        Iterator it3 = eVar2.f7215a.iterator();
                        while (it3.hasNext()) {
                            List<e.a> list = (List) eVar2.f7216b.get((String) it3.next());
                            if (list != null) {
                                for (e.a aVar : list) {
                                    if (aVar.f7217a.isAssignableFrom(cls) && cls4.isAssignableFrom(aVar.f7218b)) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        arrayList.add(aVar.f7219c);
                                    }
                                }
                            }
                        }
                    }
                    z6.f fVar = registry.f7858f;
                    synchronized (fVar) {
                        if (cls5.isAssignableFrom(cls4)) {
                            eVar = z6.g.f38083a;
                        } else {
                            Iterator it4 = fVar.f38079a.iterator();
                            while (it4.hasNext()) {
                                f.a aVar2 = (f.a) it4.next();
                                if (aVar2.f38080a.isAssignableFrom(cls4) && cls5.isAssignableFrom(aVar2.f38081b)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    eVar = aVar2.f38082c;
                                }
                            }
                            throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                        }
                    }
                    arrayList2.add(new k(cls, cls4, cls5, arrayList, eVar, registry.f7861j));
                }
            }
            if (arrayList2.isEmpty()) {
                tVar2 = null;
            } else {
                tVar2 = new t<>(cls, cls2, cls3, arrayList2, registry.f7861j);
            }
            c7.c cVar2 = registry.f7860i;
            synchronized (cVar2.f7211a) {
                w.h hVar = cVar2.f7211a;
                h7.i iVar = new h7.i(cls, cls2, cls3);
                if (tVar2 != null) {
                    obj = tVar2;
                } else {
                    obj = c7.c.f7210c;
                }
                hVar.put(iVar, obj);
            }
            return tVar2;
        }
        return tVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r1 = (k6.d<X>) r3.f7208b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <X> k6.d<X> d(X x10) {
        k6.d<X> dVar;
        c7.a aVar = this.f24133c.f7889b.f7854b;
        Class<?> cls = x10.getClass();
        synchronized (aVar) {
            Iterator it = aVar.f7206a.iterator();
            while (true) {
                if (it.hasNext()) {
                    a.C0082a c0082a = (a.C0082a) it.next();
                    if (c0082a.f7207a.isAssignableFrom(cls)) {
                        break;
                    }
                } else {
                    dVar = null;
                    break;
                }
            }
        }
        if (dVar != null) {
            return dVar;
        }
        throw new Registry.NoSourceEncoderAvailableException(x10.getClass());
    }

    public final <Z> k6.k<Z> e(Class<Z> cls) {
        k6.k<Z> kVar = (k6.k) this.f24139j.get(cls);
        if (kVar == null) {
            Iterator<Map.Entry<Class<?>, k6.k<?>>> it = this.f24139j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, k6.k<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    kVar = (k6.k) next.getValue();
                    break;
                }
            }
        }
        if (kVar == null) {
            if (this.f24139j.isEmpty() && this.f24146q) {
                throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
            }
            return t6.a.f31535b;
        }
        return kVar;
    }
}
