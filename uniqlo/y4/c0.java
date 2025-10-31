package y4;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: TransitionValues.java */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: b, reason: collision with root package name */
    public final View f36535b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f36534a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<w> f36536c = new ArrayList<>();

    @Deprecated
    public c0() {
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f36535b == c0Var.f36535b && this.f36534a.equals(c0Var.f36534a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36534a.hashCode() + (this.f36535b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder m4 = a2.p.m("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        m4.append(this.f36535b);
        m4.append("\n");
        String h = a0.f.h(m4.toString(), "    values:");
        HashMap hashMap = this.f36534a;
        for (String str : hashMap.keySet()) {
            h = h + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return h;
    }

    public c0(@NonNull View view) {
        this.f36535b = view;
    }
}
