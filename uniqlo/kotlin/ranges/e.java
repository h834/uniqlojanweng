package kotlin.ranges;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveRanges.kt */
@Metadata
/* loaded from: classes2.dex */
public final class e extends d {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f21814e = new a(null);

    /* compiled from: PrimitiveRanges.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new e(1L, 0L);
    }

    public e(long j10, long j11) {
        super(j10, j11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r0 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (!(obj instanceof e)) {
            return false;
        }
        long j10 = this.f21811a;
        long j11 = this.f21812b;
        if (j10 > j11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            e eVar = (e) obj;
            if (eVar.f21811a > eVar.f21812b) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        e eVar2 = (e) obj;
        if (j10 != eVar2.f21811a || j11 != eVar2.f21812b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        boolean z10;
        long j10 = this.f21811a;
        long j11 = this.f21812b;
        if (j10 > j11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return -1;
        }
        return (int) ((31 * (j10 ^ (j10 >>> 32))) + ((j11 >>> 32) ^ j11));
    }

    @NotNull
    public final String toString() {
        return this.f21811a + ".." + this.f21812b;
    }
}
