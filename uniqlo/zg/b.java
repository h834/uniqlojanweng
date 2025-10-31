package zg;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: DefaultUserAgentPublisher.java */
/* loaded from: classes2.dex */
public final class b implements g {

    /* renamed from: a, reason: collision with root package name */
    public final String f38376a;

    /* renamed from: b, reason: collision with root package name */
    public final c f38377b;

    public b(Set<d> set, c cVar) {
        this.f38376a = b(set);
        this.f38377b = cVar;
    }

    public static String b(Set<d> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb2.append(next.a());
            sb2.append('/');
            sb2.append(next.b());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // zg.g
    public final String a() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        c cVar = this.f38377b;
        synchronized (cVar.f38379a) {
            unmodifiableSet = Collections.unmodifiableSet(cVar.f38379a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.f38376a;
        if (isEmpty) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        synchronized (cVar.f38379a) {
            unmodifiableSet2 = Collections.unmodifiableSet(cVar.f38379a);
        }
        sb2.append(b(unmodifiableSet2));
        return sb2.toString();
    }
}
