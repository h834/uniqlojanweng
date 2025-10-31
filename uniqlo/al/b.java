package al;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: LiveStationBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Long f1191a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f1192b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<c> f1193c;

    public b() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f1191a, bVar.f1191a) && Intrinsics.a(this.f1192b, bVar.f1192b) && Intrinsics.a(this.f1193c, bVar.f1193c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        Long l10 = this.f1191a;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int i11 = hashCode * 31;
        Long l11 = this.f1192b;
        if (l11 != null) {
            i10 = l11.hashCode();
        }
        return this.f1193c.hashCode() + ((i11 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LiveStationBannerBusinessModel(startTime=");
        sb2.append(this.f1191a);
        sb2.append(", endTime=");
        sb2.append(this.f1192b);
        sb2.append(", liveStationChildren=");
        return androidx.activity.b.i(sb2, this.f1193c, ")");
    }

    public b(Long l10, Long l11, @NotNull List<c> liveStationChildren) {
        Intrinsics.checkNotNullParameter(liveStationChildren, "liveStationChildren");
        this.f1191a = l10;
        this.f1192b = l11;
        this.f1193c = liveStationChildren;
    }

    public b(int i10) {
        this(null, null, b0.f39229a);
    }
}
