package wk;

import com.fastretailing.data.iq.entity.Bubble;
import com.fastretailing.data.iq.entity.Icon;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqConfigBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Icon f34371a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Bubble f34372b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f34373c;

    public a(@NotNull Icon icon, @NotNull Bubble bubble, @NotNull String page) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Intrinsics.checkNotNullParameter(page, "page");
        this.f34371a = icon;
        this.f34372b = bubble;
        this.f34373c = page;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f34371a, aVar.f34371a) && Intrinsics.a(this.f34372b, aVar.f34372b) && Intrinsics.a(this.f34373c, aVar.f34373c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34373c.hashCode() + ((this.f34372b.hashCode() + (this.f34371a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IqConfigBusinessModel(icon=");
        sb2.append(this.f34371a);
        sb2.append(", bubble=");
        sb2.append(this.f34372b);
        sb2.append(", page=");
        return a0.a.n(sb2, this.f34373c, ")");
    }
}
