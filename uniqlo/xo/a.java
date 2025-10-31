package xo;

import h1.v;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public abstract class a<T extends v> extends hp.a<T> {

    /* renamed from: d, reason: collision with root package name */
    public final int f36321d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f36322e;

    public a(int i10, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f36321d = i10;
        this.f36322e = tag;
    }

    @Override // gp.i
    public final int e() {
        return this.f36321d;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.getClass() == getClass() && Intrinsics.a(((a) other).f36322e, this.f36322e)) {
            return true;
        }
        return false;
    }
}
