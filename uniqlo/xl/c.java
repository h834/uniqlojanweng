package xl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInfoBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList<String> f35837a;

    public c(@NotNull ArrayList<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        this.f35837a = names;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && Intrinsics.a(this.f35837a, ((c) obj).f35837a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35837a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "CampaignName(names=" + this.f35837a + ")";
    }
}
