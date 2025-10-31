package u7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsER.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("result")
    private final b f32239a = null;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("status")
    private final String f32240b = null;

    public final b a() {
        return this.f32239a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f32239a, aVar.f32239a) && Intrinsics.a(this.f32240b, aVar.f32240b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        b bVar = this.f32239a;
        int i10 = 0;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f32240b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CmsER(result=");
        sb2.append(this.f32239a);
        sb2.append(", status=");
        return androidx.activity.b.h(sb2, this.f32240b, ')');
    }
}
