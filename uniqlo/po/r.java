package po;

import an.a1;
import android.net.Uri;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchContentsUriListener.kt */
/* loaded from: classes2.dex */
public final class r extends an.k {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final List<String> f27882f = zr.p.e("limited-offer", "sale", "multi-buy", "new");

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final List<String> f27883g = zr.p.e("women", "men", "kids", "baby");

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final fn.a f27884d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27885e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull k7.b endpoint, @NotNull fn.a navigator, String str) {
        super(endpoint, navigator, str);
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f27884d = navigator;
        this.f27885e = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x004d, code lost:
    
        if (po.r.f27883g.contains(r8) != false) goto L8;
     */
    @Override // an.k, an.e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(int i10, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        int id2 = a1.PRODUCT_PICKUP.getId();
        String str = this.f27885e;
        String str2 = null;
        fn.a aVar = this.f27884d;
        if (i10 == id2) {
            List<String> pathSegments = uri.getPathSegments();
            String str3 = pathSegments.get(3);
            String str4 = pathSegments.get(4);
            Intrinsics.c(str3);
            Locale locale = Locale.ROOT;
            String lowerCase = str3.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!f27882f.contains(lowerCase)) {
                Intrinsics.c(str4);
                String lowerCase2 = str4.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            if (str != null) {
                Intrinsics.c(str4);
                String lowerCase3 = str4.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                String n10 = kotlin.text.n.n(str, lowerCase3, "");
                if (n10 != null) {
                    String upperCase = str4.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    String n11 = kotlin.text.n.n(n10, upperCase, "");
                    if (n11 != null) {
                        str2 = kotlin.text.r.S(n11).toString();
                    }
                }
            }
            fn.a.w(aVar, str3, str4, str2, 8);
            return false;
        }
        if (i10 == a1.PRODUCT_PICKUP_FEATURE_KEY.getId()) {
            String str5 = uri.getPathSegments().get(3);
            Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
            fn.a.w(aVar, str5, null, str, 8);
            return false;
        }
        return super.a(i10, uri);
    }
}
