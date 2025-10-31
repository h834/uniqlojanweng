package um;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f32730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32731b;

    public d(b bVar, String str) {
        this.f32730a = bVar;
        this.f32731b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        jm.b recommendedStoresModel = (jm.b) obj;
        Intrinsics.checkNotNullParameter(recommendedStoresModel, "recommendedStoresModel");
        if (!recommendedStoresModel.f20431b.isEmpty()) {
            List<jm.a> list = recommendedStoresModel.f20431b;
            String z10 = zr.z.z(list, ",", null, null, c.f32729a, 30);
            vt.a.f33658a.a("recommended 1 : " + list, new Object[0]);
            b bVar = this.f32730a;
            v8.a<am.f, jm.c, jm.b, qm.f> aVar = bVar.f32695g;
            String str = this.f32731b;
            if (str == null) {
                str = "";
            }
            dr.s o10 = aVar.D0(str, z10).o(bVar.f14800a);
            Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
            gk.a.G5(bVar, o10, null, 3);
        }
    }
}
