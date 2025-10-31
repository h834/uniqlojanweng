package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionDatastore.kt */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13936a;

    public o(String str) {
        this.f13936a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof o) && Intrinsics.a(this.f13936a, ((o) obj).f13936a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f13936a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.h(new StringBuilder("FirebaseSessionsData(sessionId="), this.f13936a, ')');
    }
}
