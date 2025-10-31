package wl;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class q0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34759a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34760b;

    public q0(e0 e0Var, String str) {
        this.f34759a = e0Var;
        this.f34760b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        List list = (List) ((Pair) obj).f21784a;
        ArrayList arrayList = new ArrayList();
        for (T t7 : list) {
            if (lj.o0.f(((xl.m1) t7).h)) {
                arrayList.add(t7);
            }
        }
        String z11 = zr.z.z(arrayList, ",", null, null, p0.f34756a, 30);
        if (z11.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return dr.f.f12276a;
        }
        v8.a<am.f, jm.c, jm.b, qm.f> aVar = this.f34759a.f34410n;
        String str = this.f34760b;
        if (str == null) {
            str = "";
        }
        return aVar.D0(str, z11);
    }
}
