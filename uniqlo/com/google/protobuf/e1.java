package com.google.protobuf;

import com.google.protobuf.q;
import java.util.Iterator;
import java.util.Map;

/* compiled from: SmallSortedMap.java */
/* loaded from: classes2.dex */
public final class e1 extends f1<Object, Object> {
    public e1(int i10) {
        super(i10);
    }

    @Override // com.google.protobuf.f1
    public final void j() {
        if (!this.f10361d) {
            for (int i10 = 0; i10 < f(); i10++) {
                ((q.b) e(i10).getKey()).a();
            }
            Iterator<Map.Entry<Object, Object>> it = g().iterator();
            while (it.hasNext()) {
                ((q.b) it.next().getKey()).a();
            }
        }
        super.j();
    }

    @Override // com.google.protobuf.f1, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
