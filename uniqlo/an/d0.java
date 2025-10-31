package an;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FragmentArgument.kt */
/* loaded from: classes2.dex */
public final class d0<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1421a;

    /* renamed from: b, reason: collision with root package name */
    public final T f1422b;

    public d0(@NotNull String key, T t7) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f1421a = key;
        this.f1422b = t7;
    }

    public final T a(@NotNull Fragment thisRef, @NotNull ts.h<?> property) {
        T t7;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Bundle bundle = thisRef.f3302i;
        if (bundle == null || (t7 = (T) bundle.get(this.f1421a)) == null) {
            return this.f1422b;
        }
        return t7;
    }
}
