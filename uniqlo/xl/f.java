package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<g> f35866a;

    public f() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f) && Intrinsics.a(this.f35866a, ((f) obj).f35866a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35866a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("CollectionProductBusinessModel(collectionModel="), this.f35866a, ")");
    }

    public f(int i10) {
        this(zr.b0.f39229a);
    }

    public f(@NotNull List<g> collectionModel) {
        Intrinsics.checkNotNullParameter(collectionModel, "collectionModel");
        this.f35866a = collectionModel;
    }
}
