package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final List<a> f30906a;

    public e1(List<a> list) {
        this.f30906a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e1) && Intrinsics.a(this.f30906a, ((e1) obj).f30906a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        List<a> list = this.f30906a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("NewCategoryData(accordionData="), this.f30906a, ")");
    }

    public e1() {
        this(null);
    }
}
