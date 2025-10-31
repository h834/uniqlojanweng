package hi;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatUPCEANReader.java */
/* loaded from: classes2.dex */
public final class p extends q {

    /* renamed from: b, reason: collision with root package name */
    public static final v[] f15879b = new v[0];

    /* renamed from: a, reason: collision with root package name */
    public final v[] f15880a;

    public p(Map<sh.b, ?> map) {
        Collection collection;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(sh.b.POSSIBLE_FORMATS);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(sh.a.EAN_13)) {
                arrayList.add(new i());
            } else if (collection.contains(sh.a.UPC_A)) {
                arrayList.add(new s());
            }
            if (collection.contains(sh.a.EAN_8)) {
                arrayList.add(new k());
            }
            if (collection.contains(sh.a.UPC_E)) {
                arrayList.add(new x());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new i());
            arrayList.add(new k());
            arrayList.add(new x());
        }
        this.f15880a = (v[]) arrayList.toArray(f15879b);
    }

    @Override // hi.q
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        boolean z10;
        Collection collection;
        boolean z11;
        int[] o10 = v.o(aVar);
        for (v vVar : this.f15880a) {
            try {
                sh.k m4 = vVar.m(i10, aVar, o10, map);
                sh.a aVar2 = m4.f30822d;
                sh.a aVar3 = sh.a.EAN_13;
                String str = m4.f30819a;
                if (aVar2 == aVar3 && str.charAt(0) == '0') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (map == null) {
                    collection = null;
                } else {
                    collection = (Collection) map.get(sh.b.POSSIBLE_FORMATS);
                }
                if (collection != null && !collection.contains(sh.a.UPC_A)) {
                    z11 = false;
                    if (!z10 && z11) {
                        sh.k kVar = new sh.k(str.substring(1), m4.f30820b, m4.f30821c, sh.a.UPC_A);
                        kVar.a(m4.f30823e);
                        return kVar;
                    }
                    return m4;
                }
                z11 = true;
                if (!z10) {
                }
                return m4;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.f10502c;
    }

    @Override // hi.q, sh.j
    public final void reset() {
        for (v vVar : this.f15880a) {
            vVar.getClass();
        }
    }
}
