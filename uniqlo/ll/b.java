package ll;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f22563a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f22564b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<d> f22565c;

    public b(int i10, @NotNull String lastMessageId, @NotNull List<d> items) {
        Intrinsics.checkNotNullParameter(lastMessageId, "lastMessageId");
        Intrinsics.checkNotNullParameter(items, "items");
        this.f22563a = i10;
        this.f22564b = lastMessageId;
        this.f22565c = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f22563a == bVar.f22563a && Intrinsics.a(this.f22564b, bVar.f22564b) && Intrinsics.a(this.f22565c, bVar.f22565c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22565c.hashCode() + a0.a.d(this.f22564b, Integer.hashCode(this.f22563a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MessageBusinessModel(lastTimestamp=");
        sb2.append(this.f22563a);
        sb2.append(", lastMessageId=");
        sb2.append(this.f22564b);
        sb2.append(", items=");
        return androidx.activity.b.i(sb2, this.f22565c, ")");
    }
}
