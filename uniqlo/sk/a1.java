package sk;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<h2> f30874a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30875b;

    /* renamed from: c, reason: collision with root package name */
    public final e7.c<Drawable> f30876c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30877d;

    public a1() {
        throw null;
    }

    public a1(List videoImageDataList, boolean z10) {
        Intrinsics.checkNotNullParameter(videoImageDataList, "videoImageDataList");
        this.f30874a = videoImageDataList;
        this.f30875b = z10;
        this.f30876c = null;
        this.f30877d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        if (Intrinsics.a(this.f30874a, a1Var.f30874a) && this.f30875b == a1Var.f30875b && Intrinsics.a(null, null) && Intrinsics.a(this.f30876c, a1Var.f30876c) && this.f30877d == a1Var.f30877d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (Boolean.hashCode(this.f30875b) + (this.f30874a.hashCode() * 31)) * 31;
        int i10 = 0;
        int i11 = (hashCode + 0) * 31;
        e7.c<Drawable> cVar = this.f30876c;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return Boolean.hashCode(this.f30877d) + ((i11 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaCarouselData(videoImageDataList=" + this.f30874a + ", isLinkImage=" + this.f30875b + ", adapter=null, target=" + this.f30876c + ", isAttachedToWindow=" + this.f30877d + ")";
    }
}
