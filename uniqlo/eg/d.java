package eg;

import androidx.annotation.NonNull;

/* compiled from: Button.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final o f12922a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f12923b;

    public d(o oVar, String str) {
        this.f12922a = oVar;
        this.f12923b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (hashCode() == dVar.hashCode() && this.f12922a.equals(dVar.f12922a) && this.f12923b.equals(dVar.f12923b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12923b.hashCode() + this.f12922a.hashCode();
    }
}
