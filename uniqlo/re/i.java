package re;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ComponentRuntime.java */
/* loaded from: classes2.dex */
public final class i implements b, p004if.a {
    public static final g h = new g(0);

    /* renamed from: e, reason: collision with root package name */
    public final l f29637e;

    /* renamed from: g, reason: collision with root package name */
    public final e f29639g;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f29633a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f29634b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f29635c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f29636d = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference<Boolean> f29638f = new AtomicReference<>();

    public i(Executor executor, ArrayList arrayList, ArrayList arrayList2, e eVar) {
        l lVar = new l(executor);
        this.f29637e = lVar;
        this.f29639g = eVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(a.c(lVar, l.class, nf.d.class, nf.c.class));
        arrayList3.add(a.c(this, p004if.a.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                arrayList3.add(aVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((fg.b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f29639g.a(componentRegistrar));
                        it3.remove();
                    }
                } catch (InvalidRegistrarException e10) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((a) it4.next()).f29614b.toArray();
                int length = array.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        Object obj = array[i10];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f29636d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f29636d.add(obj.toString());
                        }
                        i10++;
                    }
                }
            }
            if (this.f29633a.isEmpty()) {
                j.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f29633a.keySet());
                arrayList6.addAll(arrayList3);
                j.a(arrayList6);
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                final a aVar2 = (a) it5.next();
                this.f29633a.put(aVar2, new m(new fg.b() { // from class: re.f
                    @Override // fg.b
                    public final Object get() {
                        i iVar = i.this;
                        iVar.getClass();
                        a aVar3 = aVar2;
                        return aVar3.f29618f.g(new r(aVar3, iVar));
                    }
                }));
            }
            arrayList5.addAll(k(arrayList3));
            arrayList5.addAll(l());
            j();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((Runnable) it6.next()).run();
        }
        Boolean bool = this.f29638f.get();
        if (bool != null) {
            i(this.f29633a, bool.booleanValue());
        }
    }

    @Override // re.b
    public final synchronized <T> fg.b<Set<T>> b(q<T> qVar) {
        n nVar = (n) this.f29635c.get(qVar);
        if (nVar != null) {
            return nVar;
        }
        return h;
    }

    @Override // re.b
    public final <T> fg.a<T> d(q<T> qVar) {
        fg.b<T> f10 = f(qVar);
        if (f10 == null) {
            return new p(p.f29657c, p.f29658d);
        }
        if (f10 instanceof p) {
            return (p) f10;
        }
        return new p(null, f10);
    }

    @Override // re.b
    public final synchronized <T> fg.b<T> f(q<T> qVar) {
        if (qVar != null) {
        } else {
            throw new NullPointerException("Null interface requested.");
        }
        return (fg.b) this.f29634b.get(qVar);
    }

    public final void i(Map<a<?>, fg.b<?>> map, boolean z10) {
        ArrayDeque<nf.a> arrayDeque;
        Set<Map.Entry> entrySet;
        boolean z11;
        for (Map.Entry<a<?>, fg.b<?>> entry : map.entrySet()) {
            a<?> key = entry.getKey();
            fg.b<?> value = entry.getValue();
            int i10 = key.f29616d;
            boolean z12 = false;
            if (i10 == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (i10 == 2) {
                    z12 = true;
                }
                if (z12 && z10) {
                }
            }
            value.get();
        }
        l lVar = this.f29637e;
        synchronized (lVar) {
            try {
                arrayDeque = lVar.f29649b;
                if (arrayDeque != null) {
                    lVar.f29649b = null;
                } else {
                    arrayDeque = null;
                }
            } finally {
            }
        }
        if (arrayDeque != null) {
            for (nf.a aVar : arrayDeque) {
                aVar.getClass();
                synchronized (lVar) {
                    ArrayDeque arrayDeque2 = lVar.f29649b;
                    if (arrayDeque2 != null) {
                        arrayDeque2.add(aVar);
                    } else {
                        synchronized (lVar) {
                            Map map2 = (Map) lVar.f29648a.get(null);
                            if (map2 == null) {
                                entrySet = Collections.emptySet();
                            } else {
                                entrySet = map2.entrySet();
                            }
                        }
                        for (Map.Entry entry2 : entrySet) {
                            ((Executor) entry2.getValue()).execute(new l0.g(8, entry2, aVar));
                        }
                    }
                }
            }
        }
    }

    public final void j() {
        boolean z10;
        boolean z11;
        for (a aVar : this.f29633a.keySet()) {
            for (k kVar : aVar.f29615c) {
                boolean z12 = true;
                if (kVar.f29646b == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                q<?> qVar = kVar.f29645a;
                if (z10) {
                    HashMap hashMap = this.f29635c;
                    if (!hashMap.containsKey(qVar)) {
                        hashMap.put(qVar, new n(Collections.emptySet()));
                    }
                }
                HashMap hashMap2 = this.f29634b;
                if (hashMap2.containsKey(qVar)) {
                    continue;
                } else {
                    int i10 = kVar.f29646b;
                    if (i10 == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        if (i10 != 2) {
                            z12 = false;
                        }
                        if (!z12) {
                            hashMap2.put(qVar, new p(p.f29657c, p.f29658d));
                        }
                    } else {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", aVar, qVar));
                    }
                }
            }
        }
    }

    public final ArrayList k(ArrayList arrayList) {
        boolean z10;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f29617e == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                fg.b bVar = (fg.b) this.f29633a.get(aVar);
                Iterator it2 = aVar.f29614b.iterator();
                while (it2.hasNext()) {
                    q qVar = (q) it2.next();
                    HashMap hashMap = this.f29634b;
                    if (!hashMap.containsKey(qVar)) {
                        hashMap.put(qVar, bVar);
                    } else {
                        arrayList2.add(new s1.a(15, (p) ((fg.b) hashMap.get(qVar)), bVar));
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList l() {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f29633a.entrySet()) {
            a aVar = (a) entry.getKey();
            if (aVar.f29617e == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                fg.b bVar = (fg.b) entry.getValue();
                Iterator it = aVar.f29614b.iterator();
                while (it.hasNext()) {
                    q qVar = (q) it.next();
                    if (!hashMap.containsKey(qVar)) {
                        hashMap.put(qVar, new HashSet());
                    }
                    ((Set) hashMap.get(qVar)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            Object key = entry2.getKey();
            HashMap hashMap2 = this.f29635c;
            if (!hashMap2.containsKey(key)) {
                hashMap2.put((q) entry2.getKey(), new n((Set) ((Collection) entry2.getValue())));
            } else {
                n nVar = (n) hashMap2.get(entry2.getKey());
                Iterator it2 = ((Set) entry2.getValue()).iterator();
                while (it2.hasNext()) {
                    arrayList.add(new s1.b(5, nVar, (fg.b) it2.next()));
                }
            }
        }
        return arrayList;
    }
}
