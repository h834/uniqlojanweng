package im;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po.t;

/* compiled from: SearchSuggestionTab.kt */
/* loaded from: classes2.dex */
public final class i implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f17085a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final t f17086b;

    public i(int i10, @NotNull t listType) {
        Intrinsics.checkNotNullParameter(listType, "listType");
        this.f17085a = i10;
        this.f17086b = listType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f17085a == iVar.f17085a && this.f17086b == iVar.f17086b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17086b.hashCode() + (Integer.hashCode(this.f17085a) * 31);
    }

    @NotNull
    public final String toString() {
        return "SearchSuggestionTab(titleRes=" + this.f17085a + ", listType=" + this.f17086b + ")";
    }
}
