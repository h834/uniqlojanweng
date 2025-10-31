package rt;

import java.lang.reflect.Array;

/* compiled from: ParameterHandler.java */
/* loaded from: classes2.dex */
public final class u extends v<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f30132a;

    public u(v vVar) {
        this.f30132a = vVar;
    }

    @Override // rt.v
    public final void a(x xVar, Object obj) {
        if (obj == null) {
            return;
        }
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f30132a.a(xVar, Array.get(obj, i10));
        }
    }
}
