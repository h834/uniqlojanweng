package k9;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Registration.kt */
/* loaded from: classes.dex */
public final class a0 implements SPABFFResponse {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("status")
    private final String f20655a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("result")
    private final b0 f20656b;

    public final b0 a() {
        return this.f20656b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (Intrinsics.a(this.f20655a, a0Var.f20655a) && Intrinsics.a(this.f20656b, a0Var.f20656b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f20655a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        b0 b0Var = this.f20656b;
        if (b0Var != null) {
            i10 = b0Var.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "Registration(status=" + this.f20655a + ", result=" + this.f20656b + ')';
    }
}
