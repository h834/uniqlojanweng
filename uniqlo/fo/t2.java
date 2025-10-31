package fo;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductUriListener.kt */
/* loaded from: classes2.dex */
public final class t2 extends an.k {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final fn.a f14351d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final an.a0 f14352e;

    public /* synthetic */ t2(fn.a aVar, androidx.fragment.app.v vVar, an.a0 a0Var, k7.b bVar) {
        this(aVar, vVar, a0Var, bVar, null);
    }

    @Override // an.k, an.e2
    public final boolean a(int i10, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!this.f14352e.Q()) {
            return super.a(i10, uri);
        }
        if (i10 == an.a1.CATALOG_L3_CATEGORY.getId()) {
            List<String> pathSegments = uri.getPathSegments();
            fn.a aVar = this.f14351d;
            String str = pathSegments.get(2);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = str;
            String str3 = pathSegments.get(3);
            Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
            fn.a.g(aVar, str2, str3, pathSegments.get(4), null, null, null, null, null, 1016);
            return false;
        }
        if (i10 == an.a1.CATALOG_L3_CLASS.getId()) {
            List<String> pathSegments2 = uri.getPathSegments();
            fn.a aVar2 = this.f14351d;
            String str4 = pathSegments2.get(2);
            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
            String str5 = pathSegments2.get(3);
            Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
            fn.a.g(aVar2, str4, str5, null, null, null, null, null, null, 1020);
            return false;
        }
        if (i10 == an.a1.CATALOG_L2.getId()) {
            String str6 = uri.getPathSegments().get(2);
            Intrinsics.checkNotNullExpressionValue(str6, "get(...)");
            this.f14351d.h(str6);
            return false;
        }
        return super.a(i10, uri);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(@NotNull fn.a navigator, @NotNull androidx.fragment.app.v activity, @NotNull an.a0 featureFlagsConfiguration, @NotNull k7.b endpoint, String str) {
        super(endpoint, navigator, str);
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f14351d = navigator;
        this.f14352e = featureFlagsConfiguration;
    }
}
