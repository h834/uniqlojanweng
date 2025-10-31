package ol;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ol.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingData.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a.C0344a.EnumC0345a> f26641a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<a.C0344a.b> f26642b;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends a.C0344a.EnumC0345a> categoryList, @NotNull List<? extends a.C0344a.b> fashionTasteList) {
        Intrinsics.checkNotNullParameter(categoryList, "categoryList");
        Intrinsics.checkNotNullParameter(fashionTasteList, "fashionTasteList");
        this.f26641a = categoryList;
        this.f26642b = fashionTasteList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f26641a, bVar.f26641a) && Intrinsics.a(this.f26642b, bVar.f26642b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26642b.hashCode() + (this.f26641a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "NewOnboardingData(categoryList=" + this.f26641a + ", fashionTasteList=" + this.f26642b + ")";
    }
}
