package eg;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: ImageData.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f12933a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f12934b = null;

    public g(@NonNull String str) {
        this.f12933a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (hashCode() == gVar.hashCode() && this.f12933a.equals(gVar.f12933a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        Bitmap bitmap = this.f12934b;
        if (bitmap != null) {
            i10 = bitmap.hashCode();
        } else {
            i10 = 0;
        }
        return this.f12933a.hashCode() + i10;
    }
}
