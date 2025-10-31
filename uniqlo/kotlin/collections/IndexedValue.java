package kotlin.collections;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexedValue.kt */
@Metadata
/* loaded from: classes2.dex */
public final class IndexedValue<T> {

    /* renamed from: a, reason: collision with root package name */
    public final int f21787a;

    /* renamed from: b, reason: collision with root package name */
    public final T f21788b;

    public IndexedValue(int i10, T t7) {
        this.f21787a = i10;
        this.f21788b = t7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        if (this.f21787a == indexedValue.f21787a && Intrinsics.a(this.f21788b, indexedValue.f21788b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f21787a) * 31;
        T t7 = this.f21788b;
        if (t7 == null) {
            hashCode = 0;
        } else {
            hashCode = t7.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "IndexedValue(index=" + this.f21787a + ", value=" + this.f21788b + ')';
    }
}
