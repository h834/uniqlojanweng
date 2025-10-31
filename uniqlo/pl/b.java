package pl;

import a0.f;
import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingFashionTasteBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f27591a;

    /* renamed from: b, reason: collision with root package name */
    public final int f27592b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f27593c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f27594d;

    public b(int i10, int i11, @NotNull String gaLabel) {
        Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
        this.f27591a = i10;
        this.f27592b = i11;
        this.f27593c = false;
        this.f27594d = gaLabel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f27591a == bVar.f27591a && this.f27592b == bVar.f27592b && this.f27593c == bVar.f27593c && Intrinsics.a(this.f27594d, bVar.f27594d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27594d.hashCode() + f.d(this.f27593c, x.c(this.f27592b, Integer.hashCode(this.f27591a) * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        boolean z10 = this.f27593c;
        StringBuilder sb2 = new StringBuilder("NewOnboardingFashionTasteBusinessModel(fashionTasteName=");
        sb2.append(this.f27591a);
        sb2.append(", fashionTasteImage=");
        sb2.append(this.f27592b);
        sb2.append(", isSelected=");
        sb2.append(z10);
        sb2.append(", gaLabel=");
        return a0.a.n(sb2, this.f27594d, ")");
    }
}
