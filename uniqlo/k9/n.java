package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DPayInformation.kt */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("docomoSpecifiedParameter")
    @NotNull
    private final String f20706a;

    public n(@NotNull String docomoSpecifiedParameter) {
        Intrinsics.checkNotNullParameter(docomoSpecifiedParameter, "docomoSpecifiedParameter");
        this.f20706a = docomoSpecifiedParameter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof n) && Intrinsics.a(this.f20706a, ((n) obj).f20706a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20706a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.h(new StringBuilder("DPayInformation(docomoSpecifiedParameter="), this.f20706a, ')');
    }
}
