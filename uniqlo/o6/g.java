package o6;

import java.util.ArrayList;
import java.util.HashMap;
import o6.l;

/* compiled from: GroupedLinkedMap.java */
/* loaded from: classes.dex */
public final class g<K extends l, V> {

    /* renamed from: a, reason: collision with root package name */
    public final a<K, V> f25592a = new a<>();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f25593b = new HashMap();

    /* compiled from: GroupedLinkedMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final K f25594a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList f25595b;

        /* renamed from: c, reason: collision with root package name */
        public a<K, V> f25596c;

        /* renamed from: d, reason: collision with root package name */
        public a<K, V> f25597d;

        public a() {
            this(null);
        }

        public a(K k10) {
            this.f25597d = this;
            this.f25596c = this;
            this.f25594a = k10;
        }
    }

    public final V a(K k10) {
        a aVar;
        int i10;
        HashMap hashMap = this.f25593b;
        a aVar2 = (a) hashMap.get(k10);
        if (aVar2 == null) {
            a aVar3 = new a(k10);
            hashMap.put(k10, aVar3);
            aVar = aVar3;
        } else {
            k10.a();
            aVar = aVar2;
        }
        a<K, V> aVar4 = aVar.f25597d;
        aVar4.f25596c = aVar.f25596c;
        aVar.f25596c.f25597d = aVar4;
        a<K, V> aVar5 = this.f25592a;
        aVar.f25597d = aVar5;
        a<K, V> aVar6 = aVar5.f25596c;
        aVar.f25596c = aVar6;
        aVar6.f25597d = aVar;
        aVar.f25597d.f25596c = aVar;
        ArrayList arrayList = aVar.f25595b;
        if (arrayList != null) {
            i10 = arrayList.size();
        } else {
            i10 = 0;
        }
        if (i10 > 0) {
            return (V) aVar.f25595b.remove(i10 - 1);
        }
        return null;
    }

    public final void b(K k10, V v4) {
        HashMap hashMap = this.f25593b;
        a aVar = (a) hashMap.get(k10);
        if (aVar == null) {
            aVar = new a(k10);
            a<K, V> aVar2 = aVar.f25597d;
            aVar2.f25596c = aVar.f25596c;
            aVar.f25596c.f25597d = aVar2;
            a<K, V> aVar3 = this.f25592a;
            aVar.f25597d = aVar3.f25597d;
            aVar.f25596c = aVar3;
            aVar3.f25597d = aVar;
            aVar.f25597d.f25596c = aVar;
            hashMap.put(k10, aVar);
        } else {
            k10.a();
        }
        if (aVar.f25595b == null) {
            aVar.f25595b = new ArrayList();
        }
        aVar.f25595b.add(v4);
    }

    public final V c() {
        int i10;
        a<K, V> aVar = this.f25592a;
        a aVar2 = aVar.f25597d;
        while (true) {
            V v4 = null;
            if (aVar2.equals(aVar)) {
                return null;
            }
            ArrayList arrayList = aVar2.f25595b;
            if (arrayList != null) {
                i10 = arrayList.size();
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                v4 = (V) aVar2.f25595b.remove(i10 - 1);
            }
            if (v4 != null) {
                return v4;
            }
            a<K, V> aVar3 = aVar2.f25597d;
            aVar3.f25596c = aVar2.f25596c;
            aVar2.f25596c.f25597d = aVar3;
            HashMap hashMap = this.f25593b;
            Object obj = aVar2.f25594a;
            hashMap.remove(obj);
            ((l) obj).a();
            aVar2 = aVar2.f25597d;
        }
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a<K, V> aVar = this.f25592a;
        a aVar2 = aVar.f25596c;
        boolean z10 = false;
        while (!aVar2.equals(aVar)) {
            sb2.append('{');
            sb2.append(aVar2.f25594a);
            sb2.append(':');
            ArrayList arrayList = aVar2.f25595b;
            if (arrayList != null) {
                i10 = arrayList.size();
            } else {
                i10 = 0;
            }
            sb2.append(i10);
            sb2.append("}, ");
            aVar2 = aVar2.f25596c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
