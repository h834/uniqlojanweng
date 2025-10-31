package pl;

import a0.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingCategoryBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f27588a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f27589b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27590c;

    public a(@NotNull String gaLabel, int i10) {
        Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
        this.f27588a = i10;
        this.f27589b = false;
        this.f27590c = gaLabel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f27588a == aVar.f27588a && this.f27589b == aVar.f27589b && Intrinsics.a(this.f27590c, aVar.f27590c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27590c.hashCode() + f.d(this.f27589b, Integer.hashCode(this.f27588a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        boolean z10 = this.f27589b;
        StringBuilder sb2 = new StringBuilder("NewOnboardingCategoryBusinessModel(categoryName=");
        sb2.append(this.f27588a);
        sb2.append(", isSelected=");
        sb2.append(z10);
        sb2.append(", gaLabel=");
        return a0.a.n(sb2, this.f27590c, ")");
    }
}
