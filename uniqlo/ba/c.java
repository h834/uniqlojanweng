package ba;

import androidx.annotation.NonNull;

/* compiled from: Encoding.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f6676a;

    public c(@NonNull String str) {
        if (str != null) {
            this.f6676a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f6676a.equals(((c) obj).f6676a);
    }

    public final int hashCode() {
        return this.f6676a.hashCode() ^ 1000003;
    }

    @NonNull
    public final String toString() {
        return a0.a.n(new StringBuilder("Encoding{name=\""), this.f6676a, "\"}");
    }
}
