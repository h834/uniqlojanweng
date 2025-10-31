package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.s;
import java.util.Iterator;
import java.util.Map;

/* compiled from: SmallSortedMap.java */
/* loaded from: classes.dex */
public final class f1 extends g1<Object, Object> {
    public f1(int i10) {
        super(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    public final void j() {
        if (!this.f3115d) {
            for (int i10 = 0; i10 < f(); i10++) {
                ((s.b) e(i10).getKey()).a();
            }
            Iterator<Map.Entry<Object, Object>> it = g().iterator();
            while (it.hasNext()) {
                ((s.b) it.next().getKey()).a();
            }
        }
        super.j();
    }

    @Override // androidx.datastore.preferences.protobuf.g1, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((s.b) obj, obj2);
    }
}
