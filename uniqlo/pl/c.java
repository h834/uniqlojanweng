package pl;

import org.jetbrains.annotations.NotNull;

/* compiled from: NewOnboardingGenderBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f27595a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f27596b = false;

    public c(int i10) {
        this.f27595a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f27595a == cVar.f27595a && this.f27596b == cVar.f27596b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27596b) + (Integer.hashCode(this.f27595a) * 31);
    }

    @NotNull
    public final String toString() {
        return "NewOnboardingGenderBusinessModel(genderName=" + this.f27595a + ", isSelected=" + this.f27596b + ")";
    }
}
