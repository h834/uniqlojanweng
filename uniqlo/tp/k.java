package tp;

import aj.t;
import com.google.android.gms.common.api.a;
import io.grpc.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import tp.h;
import wd.h;

/* compiled from: RoundRobinLoadBalancer.java */
/* loaded from: classes2.dex */
public final class k extends h {

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f31903l;

    /* renamed from: m, reason: collision with root package name */
    public h.j f31904m;

    /* compiled from: RoundRobinLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class a extends h.j {
        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            return h.f.f17227e;
        }

        public final boolean equals(Object obj) {
            return obj instanceof a;
        }

        public final int hashCode() {
            return a.class.hashCode();
        }
    }

    /* compiled from: RoundRobinLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class b extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final List<h.j> f31905a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicInteger f31906b;

        /* renamed from: c, reason: collision with root package name */
        public final int f31907c;

        public b(ArrayList arrayList, AtomicInteger atomicInteger) {
            t.n("empty list", !arrayList.isEmpty());
            this.f31905a = arrayList;
            t.t(atomicInteger, "index");
            this.f31906b = atomicInteger;
            Iterator it = arrayList.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                i10 += ((h.j) it.next()).hashCode();
            }
            this.f31907c = i10;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            int andIncrement = this.f31906b.getAndIncrement() & a.e.API_PRIORITY_OTHER;
            List<h.j> list = this.f31905a;
            return list.get(andIncrement % list.size()).a(gVar);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar == this) {
                return true;
            }
            if (this.f31907c != bVar.f31907c || this.f31906b != bVar.f31906b) {
                return false;
            }
            List<h.j> list = this.f31905a;
            int size = list.size();
            List<h.j> list2 = bVar.f31905a;
            if (size != list2.size() || !new HashSet(list).containsAll(list2)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.f31907c;
        }

        public final String toString() {
            h.a aVar = new h.a(b.class.getSimpleName());
            aVar.b(this.f31905a, "subchannelPickers");
            return aVar.toString();
        }
    }

    public k(h.e eVar) {
        super(eVar);
        this.f31903l = new AtomicInteger(new Random().nextInt());
        this.f31904m = new a();
    }

    @Override // tp.h
    public final h.j h() {
        throw new UnsupportedOperationException();
    }

    @Override // tp.h
    public final void i() {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.f31831f;
        for (h.b bVar : linkedHashMap.values()) {
            if (!bVar.f31843g && bVar.f31841e == mp.l.READY) {
                arrayList.add(bVar);
            }
        }
        if (arrayList.isEmpty()) {
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                mp.l lVar = ((h.b) it.next()).f31841e;
                if (lVar == mp.l.CONNECTING || lVar == mp.l.IDLE) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
            if (z10) {
                k(mp.l.CONNECTING, new a());
                return;
            } else {
                k(mp.l.TRANSIENT_FAILURE, j(linkedHashMap.values()));
                return;
            }
        }
        k(mp.l.READY, j(arrayList));
    }

    public final b j(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((h.b) it.next()).f31842f);
        }
        return new b(arrayList, this.f31903l);
    }

    public final void k(mp.l lVar, h.j jVar) {
        if (lVar != this.f31834j || !jVar.equals(this.f31904m)) {
            this.f31832g.f(lVar, jVar);
            this.f31834j = lVar;
            this.f31904m = jVar;
        }
    }
}
