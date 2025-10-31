package sk;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class z0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<r0> f31145a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31146b;

    /* renamed from: c, reason: collision with root package name */
    public final e f31147c;

    /* renamed from: d, reason: collision with root package name */
    public gp.e<?> f31148d;

    /* renamed from: e, reason: collision with root package name */
    public final e7.c<Drawable> f31149e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f31150f;

    public z0(@NotNull List<r0> listItems, int i10, e eVar, gp.e<?> eVar2, e7.c<Drawable> cVar, boolean z10) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        this.f31145a = listItems;
        this.f31146b = i10;
        this.f31147c = eVar;
        this.f31148d = eVar2;
        this.f31149e = cVar;
        this.f31150f = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (Intrinsics.a(this.f31145a, z0Var.f31145a) && this.f31146b == z0Var.f31146b && Intrinsics.a(this.f31147c, z0Var.f31147c) && Intrinsics.a(this.f31148d, z0Var.f31148d) && Intrinsics.a(this.f31149e, z0Var.f31149e) && this.f31150f == z0Var.f31150f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int c10 = ag.x.c(this.f31146b, this.f31145a.hashCode() * 31, 31);
        int i10 = 0;
        e eVar = this.f31147c;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        int i11 = (c10 + hashCode) * 31;
        gp.e<?> eVar2 = this.f31148d;
        if (eVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = eVar2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        e7.c<Drawable> cVar = this.f31149e;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return Boolean.hashCode(this.f31150f) + ((i12 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaBannerVerticalListData(listItems=" + this.f31145a + ", genderId=" + this.f31146b + ", autoPlay=" + this.f31147c + ", adapter=" + this.f31148d + ", target=" + this.f31149e + ", isAttachedToWindow=" + this.f31150f + ")";
    }
}
