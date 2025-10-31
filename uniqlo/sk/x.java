package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.datastore.preferences.protobuf.m f31125a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<? extends m> f31126b;

    /* renamed from: c, reason: collision with root package name */
    public final int f31127c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31128d;

    public x(@NotNull androidx.datastore.preferences.protobuf.m layoutData, @NotNull List<? extends m> destinations, int i10, int i11) {
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        Intrinsics.checkNotNullParameter(destinations, "destinations");
        this.f31125a = layoutData;
        this.f31126b = destinations;
        this.f31127c = i10;
        this.f31128d = i11;
    }

    public static x a(x xVar, androidx.datastore.preferences.protobuf.m layoutData) {
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        List<? extends m> destinations = xVar.f31126b;
        Intrinsics.checkNotNullParameter(destinations, "destinations");
        return new x(layoutData, destinations, xVar.f31127c, xVar.f31128d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (Intrinsics.a(this.f31125a, xVar.f31125a) && Intrinsics.a(this.f31126b, xVar.f31126b) && this.f31127c == xVar.f31127c && this.f31128d == xVar.f31128d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31128d) + ag.x.c(this.f31127c, a2.p.c(this.f31126b, this.f31125a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "HomeItem(layoutData=" + this.f31125a + ", destinations=" + this.f31126b + ", itemsId=" + this.f31127c + ", contentId=" + this.f31128d + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(@NotNull androidx.datastore.preferences.protobuf.m layoutData, @NotNull m destination, int i10, int i11) {
        this(layoutData, (List<? extends m>) zr.o.b(destination), i10, i11);
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        Intrinsics.checkNotNullParameter(destination, "destination");
    }

    public x(androidx.datastore.preferences.protobuf.m mVar, int i10, int i11) {
        this(mVar, zr.b0.f39229a, i10, i11);
    }
}
