package kotlin.ranges;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimitiveRanges.kt */
@Metadata
/* loaded from: classes2.dex */
public final class IntRange extends c {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f21799e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final IntRange f21800f = new IntRange(1, 0);

    /* compiled from: PrimitiveRanges.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public IntRange(int i10, int i11) {
        super(i10, i11, 1);
    }

    @Override // kotlin.ranges.c
    public final boolean equals(Object obj) {
        if (obj instanceof IntRange) {
            if (!isEmpty() || !((IntRange) obj).isEmpty()) {
                IntRange intRange = (IntRange) obj;
                if (this.f21807a == intRange.f21807a) {
                    if (this.f21808b == intRange.f21808b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.c
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f21807a * 31) + this.f21808b;
    }

    @Override // kotlin.ranges.c
    public final boolean isEmpty() {
        if (this.f21807a > this.f21808b) {
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.c
    @NotNull
    public final String toString() {
        return this.f21807a + ".." + this.f21808b;
    }
}
