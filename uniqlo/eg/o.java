package eg;

import androidx.annotation.NonNull;

/* compiled from: Text.java */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f12946a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f12947b;

    public o(String str, String str2) {
        this.f12946a = str;
        this.f12947b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (hashCode() != oVar.hashCode()) {
            return false;
        }
        String str = oVar.f12946a;
        String str2 = this.f12946a;
        if ((str2 != null || str == null) && ((str2 == null || str2.equals(str)) && this.f12947b.equals(oVar.f12947b))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f12947b;
        String str2 = this.f12946a;
        if (str2 != null) {
            return str.hashCode() + str2.hashCode();
        }
        return str.hashCode();
    }
}
