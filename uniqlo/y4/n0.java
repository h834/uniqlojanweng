package y4;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;

/* compiled from: WindowIdApi18.java */
/* loaded from: classes.dex */
public final class n0 implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f36605a;

    public n0(@NonNull View view) {
        this.f36605a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof n0) && ((n0) obj).f36605a.equals(this.f36605a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36605a.hashCode();
    }
}
