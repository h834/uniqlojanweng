package ge;

import com.google.firebase.abt.AbtException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import je.a;

/* compiled from: FirebaseABTesting.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final fg.b<je.a> f14762a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14763b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f14764c = null;

    public b(fg.b bVar, String str) {
        this.f14762a = bVar;
        this.f14763b = str;
    }

    public static boolean b(ArrayList arrayList, a aVar) {
        String str = aVar.f14756a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            if (aVar2.f14756a.equals(str) && aVar2.f14757b.equals(aVar.f14757b)) {
                return true;
            }
        }
        return false;
    }

    public final void a(ArrayList arrayList) {
        ArrayDeque arrayDeque = new ArrayDeque(c());
        Integer num = this.f14764c;
        String str = this.f14763b;
        fg.b<je.a> bVar = this.f14762a;
        if (num == null) {
            this.f14764c = Integer.valueOf(bVar.get().d(str));
        }
        int intValue = this.f14764c.intValue();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            while (arrayDeque.size() >= intValue) {
                bVar.get().g(((a.c) arrayDeque.pollFirst()).f17998b);
            }
            a.c b9 = aVar.b(str);
            bVar.get().f(b9);
            arrayDeque.offer(b9);
        }
    }

    public final List<a.c> c() {
        return this.f14762a.get().h(this.f14763b);
    }

    public final void d(ArrayList arrayList) {
        e();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a.a((Map) it.next()));
        }
        boolean isEmpty = arrayList2.isEmpty();
        fg.b<je.a> bVar = this.f14762a;
        if (isEmpty) {
            e();
            Iterator<a.c> it2 = c().iterator();
            while (it2.hasNext()) {
                bVar.get().g(it2.next().f17998b);
            }
            return;
        }
        e();
        List<a.c> c10 = c();
        ArrayList arrayList3 = new ArrayList();
        for (a.c cVar : c10) {
            String[] strArr = a.f14755g;
            String str = cVar.f18000d;
            if (str == null) {
                str = "";
            }
            arrayList3.add(new a(cVar.f17998b, String.valueOf(cVar.f17999c), str, new Date(cVar.f18008m), cVar.f18001e, cVar.f18005j));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            a aVar = (a) it3.next();
            if (!b(arrayList2, aVar)) {
                arrayList4.add(aVar.b(this.f14763b));
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            bVar.get().g(((a.c) it4.next()).f17998b);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            a aVar2 = (a) it5.next();
            if (!b(arrayList3, aVar2)) {
                arrayList5.add(aVar2);
            }
        }
        a(arrayList5);
    }

    public final void e() {
        if (this.f14762a.get() != null) {
        } else {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }
}
