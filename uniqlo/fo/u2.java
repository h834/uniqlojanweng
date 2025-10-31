package fo;

import java.net.URL;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: ProductVideoManager.kt */
/* loaded from: classes2.dex */
public final class u2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f14356a = new LinkedHashMap();

    public static String a(String str) {
        String missingDelimiterValue = new URL(str).getPath();
        Intrinsics.checkNotNullExpressionValue(missingDelimiterValue, "getPath(...)");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter("/", "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int A = kotlin.text.r.A(missingDelimiterValue, "/", 6);
        if (A != -1) {
            missingDelimiterValue = missingDelimiterValue.substring(A + 1, missingDelimiterValue.length());
            Intrinsics.checkNotNullExpressionValue(missingDelimiterValue, "substring(...)");
        }
        return kotlin.text.r.R(missingDelimiterValue, ".");
    }

    @NotNull
    public static dn.h b(@NotNull String videoUrl) {
        boolean z10;
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        if (videoUrl.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String a10 = a(videoUrl);
            a.C0488a c0488a = vt.a.f33658a;
            c0488a.a(a0.a.k("getPlayerData: ", a10), new Object[0]);
            LinkedHashMap linkedHashMap = f14356a;
            Object obj = linkedHashMap.get(a10);
            if (obj == null) {
                c0488a.a(a0.f.i("getPlayerData: ", a10, " (create)"), new Object[0]);
                obj = new dn.h(0);
                linkedHashMap.put(a10, obj);
            }
            return (dn.h) obj;
        }
        return new dn.h(0);
    }
}
