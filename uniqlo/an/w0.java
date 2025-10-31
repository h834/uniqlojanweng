package an;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureFlagsConfiguration.kt */
/* loaded from: classes2.dex */
public final class w0<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f1768a = new LinkedHashMap();

    public final void a(String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, "<this>");
        this.f1768a.put(str2, str);
    }
}
