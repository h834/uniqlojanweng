package re;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: CycleDetector.java */
/* loaded from: classes2.dex */
public final class j {

    /* compiled from: CycleDetector.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final re.a<?> f29640a;

        /* renamed from: b, reason: collision with root package name */
        public final HashSet f29641b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        public final HashSet f29642c = new HashSet();

        public a(re.a<?> aVar) {
            this.f29640a = aVar;
        }
    }

    /* compiled from: CycleDetector.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final q<?> f29643a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f29644b;

        public b() {
            throw null;
        }

        public b(q qVar, boolean z10) {
            this.f29643a = qVar;
            this.f29644b = z10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!bVar.f29643a.equals(this.f29643a) || bVar.f29644b != this.f29644b) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return ((this.f29643a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f29644b).hashCode();
        }
    }

    public static void a(ArrayList arrayList) {
        boolean z10;
        boolean z11;
        boolean z12;
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (it.hasNext()) {
                re.a aVar = (re.a) it.next();
                a aVar2 = new a(aVar);
                Iterator it2 = aVar.f29614b.iterator();
                while (it2.hasNext()) {
                    q qVar = (q) it2.next();
                    if (aVar.f29617e == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean z13 = !z12;
                    b bVar = new b(qVar, z13);
                    if (!hashMap.containsKey(bVar)) {
                        hashMap.put(bVar, new HashSet());
                    }
                    Set set = (Set) hashMap.get(bVar);
                    if (!set.isEmpty() && !z13) {
                        throw new IllegalArgumentException(String.format("Multiple components provide %s.", qVar));
                    }
                    set.add(aVar2);
                }
            } else {
                Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    for (a aVar3 : (Set) it3.next()) {
                        for (k kVar : aVar3.f29640a.f29615c) {
                            if (kVar.f29647c == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                if (kVar.f29646b == 2) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                Set<a> set2 = (Set) hashMap.get(new b(kVar.f29645a, z11));
                                if (set2 != null) {
                                    for (a aVar4 : set2) {
                                        aVar3.f29641b.add(aVar4);
                                        aVar4.f29642c.add(aVar3);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it4 = hashMap.values().iterator();
                while (it4.hasNext()) {
                    hashSet.addAll((Set) it4.next());
                }
                HashSet hashSet2 = new HashSet();
                Iterator it5 = hashSet.iterator();
                while (it5.hasNext()) {
                    a aVar5 = (a) it5.next();
                    if (aVar5.f29642c.isEmpty()) {
                        hashSet2.add(aVar5);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    a aVar6 = (a) hashSet2.iterator().next();
                    hashSet2.remove(aVar6);
                    i10++;
                    Iterator it6 = aVar6.f29641b.iterator();
                    while (it6.hasNext()) {
                        a aVar7 = (a) it6.next();
                        aVar7.f29642c.remove(aVar6);
                        if (aVar7.f29642c.isEmpty()) {
                            hashSet2.add(aVar7);
                        }
                    }
                }
                if (i10 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it7 = hashSet.iterator();
                while (it7.hasNext()) {
                    a aVar8 = (a) it7.next();
                    if (!aVar8.f29642c.isEmpty() && !aVar8.f29641b.isEmpty()) {
                        arrayList2.add(aVar8.f29640a);
                    }
                }
                throw new DependencyCycleException(arrayList2);
            }
        }
    }
}
