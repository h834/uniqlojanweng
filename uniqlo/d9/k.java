package d9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PagingStatus.kt */
/* loaded from: classes.dex */
public final class k extends h {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f11807a;

    public k() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k) && Intrinsics.a(this.f11807a, ((k) obj).f11807a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f11807a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @NotNull
    public final String toString() {
        return a0.a.m(new StringBuilder("PagingStatusFailure(type="), this.f11807a, ')');
    }

    public k(Integer num) {
        this.f11807a = num;
    }

    public /* synthetic */ k(int i10) {
        this((Integer) 0);
    }
}
