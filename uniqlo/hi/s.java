package hi;

import com.google.zxing.FormatException;
import java.util.Map;
import yb.q3;

/* compiled from: UPCAReader.java */
/* loaded from: classes2.dex */
public final class s extends v {

    /* renamed from: i, reason: collision with root package name */
    public final i f15882i = new i();

    public static sh.k r(sh.k kVar) {
        String str = kVar.f30819a;
        if (str.charAt(0) == '0') {
            sh.k kVar2 = new sh.k(str.substring(1), null, kVar.f30821c, sh.a.UPC_A);
            Map<sh.l, Object> map = kVar.f30823e;
            if (map != null) {
                kVar2.a(map);
            }
            return kVar2;
        }
        throw FormatException.a();
    }

    @Override // hi.q, sh.j
    public final sh.k a(q3 q3Var) {
        return r(this.f15882i.b(q3Var, null));
    }

    @Override // hi.q, sh.j
    public final sh.k b(q3 q3Var, Map<sh.b, ?> map) {
        return r(this.f15882i.b(q3Var, map));
    }

    @Override // hi.v, hi.q
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        return r(this.f15882i.c(i10, aVar, map));
    }

    @Override // hi.v
    public final int l(zh.a aVar, int[] iArr, StringBuilder sb2) {
        return this.f15882i.l(aVar, iArr, sb2);
    }

    @Override // hi.v
    public final sh.k m(int i10, zh.a aVar, int[] iArr, Map<sh.b, ?> map) {
        return r(this.f15882i.m(i10, aVar, iArr, map));
    }

    @Override // hi.v
    public final sh.a p() {
        return sh.a.UPC_A;
    }
}
