package pm;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f27621a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27622b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27623c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<String> f27624d;

    public g0(StoreListUseCaseImpl storeListUseCaseImpl, String str, String str2, List<String> list) {
        this.f27621a = storeListUseCaseImpl;
        this.f27622b = str;
        this.f27623c = str2;
        this.f27624d = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.e
    public final void accept(Object obj) {
        wq.b c10;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        jm.b bVar = (jm.b) pair.f21784a;
        String str = (String) pair.f21785b;
        if (!bVar.f20431b.isEmpty()) {
            String z10 = zr.z.z(bVar.f20431b, ",", null, null, f0.f27617a, 30);
            StoreListUseCaseImpl storeListUseCaseImpl = this.f27621a;
            e8.a<uk.a, uk.d> aVar = storeListUseCaseImpl.f10671k;
            Intrinsics.c(str);
            String str2 = this.f27622b;
            String str3 = this.f27623c;
            if (str3 != null) {
                c10 = aVar.c(str, null, str2, str3, z10, this.f27624d, true);
                dr.s o10 = c10.o(storeListUseCaseImpl.f14800a);
                Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
                gk.a.G5(storeListUseCaseImpl, o10, null, 3);
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
    }
}
