package hi;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatOneDReader.java */
/* loaded from: classes2.dex */
public final class o extends q {

    /* renamed from: b, reason: collision with root package name */
    public static final q[] f15877b = new q[0];

    /* renamed from: a, reason: collision with root package name */
    public final q[] f15878a;

    public o(Map<sh.b, ?> map) {
        Collection collection;
        boolean z10;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(sh.b.POSSIBLE_FORMATS);
        }
        if (map != null && map.get(sh.b.ASSUME_CODE_39_CHECK_DIGIT) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(sh.a.EAN_13) || collection.contains(sh.a.UPC_A) || collection.contains(sh.a.EAN_8) || collection.contains(sh.a.UPC_E)) {
                arrayList.add(new p(map));
            }
            if (collection.contains(sh.a.CODE_39)) {
                arrayList.add(new e(z10));
            }
            if (collection.contains(sh.a.CODE_93)) {
                arrayList.add(new g());
            }
            if (collection.contains(sh.a.CODE_128)) {
                arrayList.add(new c());
            }
            if (collection.contains(sh.a.ITF)) {
                arrayList.add(new m());
            }
            if (collection.contains(sh.a.CODABAR)) {
                arrayList.add(new a());
            }
            if (collection.contains(sh.a.RSS_14)) {
                arrayList.add(new ii.e());
            }
            if (collection.contains(sh.a.RSS_EXPANDED)) {
                arrayList.add(new ji.c());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new p(map));
            arrayList.add(new e(false));
            arrayList.add(new a());
            arrayList.add(new g());
            arrayList.add(new c());
            arrayList.add(new m());
            arrayList.add(new ii.e());
            arrayList.add(new ji.c());
        }
        this.f15878a = (q[]) arrayList.toArray(f15877b);
    }

    @Override // hi.q
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        for (q qVar : this.f15878a) {
            try {
                return qVar.c(i10, aVar, map);
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.f10502c;
    }

    @Override // hi.q, sh.j
    public final void reset() {
        for (q qVar : this.f15878a) {
            qVar.reset();
        }
    }
}
