package sh;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import yb.q3;

/* compiled from: MultiFormatReader.java */
/* loaded from: classes2.dex */
public final class g implements j {

    /* renamed from: c, reason: collision with root package name */
    public static final j[] f30812c = new j[0];

    /* renamed from: a, reason: collision with root package name */
    public Map<b, ?> f30813a;

    /* renamed from: b, reason: collision with root package name */
    public j[] f30814b;

    @Override // sh.j
    public final k a(q3 q3Var) {
        d(null);
        return c(q3Var);
    }

    @Override // sh.j
    public final k b(q3 q3Var, Map<b, ?> map) {
        d(map);
        return c(q3Var);
    }

    public final k c(q3 q3Var) {
        j[] jVarArr = this.f30814b;
        if (jVarArr != null) {
            for (j jVar : jVarArr) {
                try {
                    return jVar.b(q3Var, this.f30813a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.f10502c;
    }

    public final void d(Map<b, ?> map) {
        boolean z10;
        Collection collection;
        this.f30813a = map;
        boolean z11 = true;
        if (map != null && map.containsKey(b.TRY_HARDER)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(b.POSSIBLE_FORMATS);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(a.UPC_A) && !collection.contains(a.UPC_E) && !collection.contains(a.EAN_13) && !collection.contains(a.EAN_8) && !collection.contains(a.CODABAR) && !collection.contains(a.CODE_39) && !collection.contains(a.CODE_93) && !collection.contains(a.CODE_128) && !collection.contains(a.ITF) && !collection.contains(a.RSS_14) && !collection.contains(a.RSS_EXPANDED)) {
                z11 = false;
            }
            if (z11 && !z10) {
                arrayList.add(new hi.o(map));
            }
            if (collection.contains(a.QR_CODE)) {
                arrayList.add(new qi.a());
            }
            if (collection.contains(a.DATA_MATRIX)) {
                arrayList.add(new ci.a());
            }
            if (collection.contains(a.AZTEC)) {
                arrayList.add(new th.b());
            }
            if (collection.contains(a.PDF_417)) {
                arrayList.add(new li.a());
            }
            if (collection.contains(a.MAXICODE)) {
                arrayList.add(new fi.a());
            }
            if (z11 && z10) {
                arrayList.add(new hi.o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z10) {
                arrayList.add(new hi.o(map));
            }
            arrayList.add(new qi.a());
            arrayList.add(new ci.a());
            arrayList.add(new th.b());
            arrayList.add(new li.a());
            arrayList.add(new fi.a());
            if (z10) {
                arrayList.add(new hi.o(map));
            }
        }
        this.f30814b = (j[]) arrayList.toArray(f30812c);
    }

    @Override // sh.j
    public final void reset() {
        j[] jVarArr = this.f30814b;
        if (jVarArr != null) {
            for (j jVar : jVarArr) {
                jVar.reset();
            }
        }
    }
}
