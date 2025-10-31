package hl;

import androidx.datastore.preferences.protobuf.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PdpCmsBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f15970a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15971b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15972c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f15973d;

    public e(@NotNull m data, @NotNull String type, @NotNull String gaCategory, @NotNull String gaLabel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
        Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
        this.f15970a = data;
        this.f15971b = type;
        this.f15972c = gaCategory;
        this.f15973d = gaLabel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f15970a, eVar.f15970a) && Intrinsics.a(this.f15971b, eVar.f15971b) && Intrinsics.a(this.f15972c, eVar.f15972c) && Intrinsics.a(this.f15973d, eVar.f15973d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15973d.hashCode() + a0.a.d(this.f15972c, a0.a.d(this.f15971b, this.f15970a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PdpCmsItems(data=");
        sb2.append(this.f15970a);
        sb2.append(", type=");
        sb2.append(this.f15971b);
        sb2.append(", gaCategory=");
        sb2.append(this.f15972c);
        sb2.append(", gaLabel=");
        return a0.a.n(sb2, this.f15973d, ")");
    }
}
