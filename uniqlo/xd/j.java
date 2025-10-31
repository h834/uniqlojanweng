package xd;

import java.util.Map;
import xd.l;

/* compiled from: CompactHashMap.java */
/* loaded from: classes2.dex */
public final class j extends l<Object, Object>.b<Map.Entry<Object, Object>> {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f35439e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super();
        this.f35439e = lVar;
    }

    @Override // xd.l.b
    public final Map.Entry<Object, Object> a(int i10) {
        return new l.d(i10);
    }
}
