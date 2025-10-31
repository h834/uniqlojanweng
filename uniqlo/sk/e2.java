package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e2 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final String f30907a;

    public e2(String str) {
        this.f30907a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e2) && Intrinsics.a(this.f30907a, ((e2) obj).f30907a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f30907a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public final String toString() {
        return a0.a.n(new StringBuilder("TransitionButton(label="), this.f30907a, ")");
    }
}
