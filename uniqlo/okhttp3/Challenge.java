package okhttp3;

import a0.a;
import a2.p;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Challenge.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Challenge {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25954a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f25955b;

    public Challenge(@NotNull String scheme, @NotNull Map<String, String> authParams) {
        String k10;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(authParams, "authParams");
        this.f25954a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : authParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key == null) {
                k10 = null;
            } else {
                Locale locale = Locale.US;
                k10 = p.k(locale, "US", key, locale, "this as java.lang.String).toLowerCase(locale)");
            }
            linkedHashMap.put(k10, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f25955b = unmodifiableMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Challenge) {
            Challenge challenge = (Challenge) obj;
            if (Intrinsics.a(challenge.f25954a, this.f25954a) && Intrinsics.a(challenge.f25955b, this.f25955b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f25955b.hashCode() + a.d(this.f25954a, 899, 31);
    }

    @NotNull
    public final String toString() {
        return this.f25954a + " authParams=" + this.f25955b;
    }
}
