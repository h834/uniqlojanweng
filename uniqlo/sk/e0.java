package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<f0> f30905a;

    public e0(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f30905a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e0) && Intrinsics.a(this.f30905a, ((e0) obj).f30905a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30905a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("ImageWithOverLayTextData(items="), this.f30905a, ")");
    }
}
