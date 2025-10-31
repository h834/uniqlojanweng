package bp;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.r1;

/* compiled from: StyleHintListItem.kt */
/* loaded from: classes2.dex */
public final class e extends h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final r1 f6889a;

    public e(@NotNull r1 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f6889a = item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e) && Intrinsics.a(this.f6889a, ((e) obj).f6889a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6889a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "StyleHintListContentItem(item=" + this.f6889a + ")";
    }
}
