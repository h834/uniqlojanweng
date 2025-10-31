package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinVersion.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c implements Comparable<c> {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f37730e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final c f37731f = new c();

    /* renamed from: a, reason: collision with root package name */
    public final int f37732a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final int f37733b = 9;

    /* renamed from: c, reason: collision with root package name */
    public final int f37734c = 25;

    /* renamed from: d, reason: collision with root package name */
    public final int f37735d;

    /* compiled from: KotlinVersion.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        if (r1 != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        if (1 <= new IntRange(0, 255).f21808b) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (9 <= new IntRange(0, 255).f21808b) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (25 <= new IntRange(0, 255).f21808b) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
        }
        z13 = false;
        if (z13) {
            this.f37735d = 67865;
            return;
        }
        throw new IllegalArgumentException("Version components are out of range: 1.9.25".toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(c cVar) {
        c other = cVar;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f37735d - other.f37735d;
    }

    public final boolean equals(Object obj) {
        c cVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            cVar = (c) obj;
        } else {
            cVar = null;
        }
        if (cVar != null && this.f37735d == cVar.f37735d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f37735d;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f37732a);
        sb2.append('.');
        sb2.append(this.f37733b);
        sb2.append('.');
        sb2.append(this.f37734c);
        return sb2.toString();
    }
}
