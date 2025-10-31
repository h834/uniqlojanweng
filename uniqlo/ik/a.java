package ik;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponDetailBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f17042a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f17043b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f17044c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f17045d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f17046e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f17047f;

    /* renamed from: g, reason: collision with root package name */
    public final String f17048g;

    public a(@NotNull String id2, @NotNull String name, Date date, @NotNull String commentAvailableStores, @NotNull String commentCaution, @NotNull String commentDetailedDescription, String str) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(commentAvailableStores, "commentAvailableStores");
        Intrinsics.checkNotNullParameter(commentCaution, "commentCaution");
        Intrinsics.checkNotNullParameter(commentDetailedDescription, "commentDetailedDescription");
        this.f17042a = id2;
        this.f17043b = name;
        this.f17044c = date;
        this.f17045d = commentAvailableStores;
        this.f17046e = commentCaution;
        this.f17047f = commentDetailedDescription;
        this.f17048g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f17042a, aVar.f17042a) && Intrinsics.a(this.f17043b, aVar.f17043b) && Intrinsics.a(this.f17044c, aVar.f17044c) && Intrinsics.a(this.f17045d, aVar.f17045d) && Intrinsics.a(this.f17046e, aVar.f17046e) && Intrinsics.a(this.f17047f, aVar.f17047f) && Intrinsics.a(this.f17048g, aVar.f17048g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f17043b, this.f17042a.hashCode() * 31, 31);
        int i10 = 0;
        Date date = this.f17044c;
        if (date == null) {
            hashCode = 0;
        } else {
            hashCode = date.hashCode();
        }
        int d10 = a0.a.d(this.f17047f, a0.a.d(this.f17046e, a0.a.d(this.f17045d, (d5 + hashCode) * 31, 31), 31), 31);
        String str = this.f17048g;
        if (str != null) {
            i10 = str.hashCode();
        }
        return d10 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CouponDetailBusinessModel(id=");
        sb2.append(this.f17042a);
        sb2.append(", name=");
        sb2.append(this.f17043b);
        sb2.append(", endTime=");
        sb2.append(this.f17044c);
        sb2.append(", commentAvailableStores=");
        sb2.append(this.f17045d);
        sb2.append(", commentCaution=");
        sb2.append(this.f17046e);
        sb2.append(", commentDetailedDescription=");
        sb2.append(this.f17047f);
        sb2.append(", imageUrl=");
        return a0.a.n(sb2, this.f17048g, ")");
    }
}
