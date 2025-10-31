package kotlin.ranges;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveRanges.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends kotlin.ranges.a {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f21805e = new a(null);

    /* compiled from: PrimitiveRanges.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new b((char) 1, (char) 0);
    }

    public b(char c10, char c11) {
        super(c10, c11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r3 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (!(obj instanceof b)) {
            return false;
        }
        char c10 = this.f21802a;
        char c11 = this.f21803b;
        if (Intrinsics.f(c10, c11) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            b bVar = (b) obj;
            if (Intrinsics.f(bVar.f21802a, bVar.f21803b) > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        b bVar2 = (b) obj;
        if (c10 != bVar2.f21802a || c11 != bVar2.f21803b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        boolean z10;
        char c10 = this.f21802a;
        char c11 = this.f21803b;
        if (Intrinsics.f(c10, c11) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return -1;
        }
        return (c10 * 31) + c11;
    }

    @NotNull
    public final String toString() {
        return this.f21802a + ".." + this.f21803b;
    }
}
