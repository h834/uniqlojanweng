package y9;

import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorData.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f36726a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f36727b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f36728c;

    /* renamed from: d, reason: collision with root package name */
    public final Function0<Unit> f36729d;

    public b() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f36726a == bVar.f36726a && Intrinsics.a(this.f36727b, bVar.f36727b) && Intrinsics.a(this.f36728c, bVar.f36728c) && Intrinsics.a(this.f36729d, bVar.f36729d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = Boolean.hashCode(this.f36726a) * 31;
        int i10 = 0;
        Integer num = this.f36727b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        Integer num2 = this.f36728c;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Function0<Unit> function0 = this.f36729d;
        if (function0 != null) {
            i10 = function0.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "ErrorData(hasResolution=" + this.f36726a + ", errorMessageRes=" + this.f36727b + ", buttonTextRes=" + this.f36728c + ", resolution=" + this.f36729d + ')';
    }

    public b(boolean z10, Integer num, Integer num2, Function0<Unit> function0) {
        this.f36726a = z10;
        this.f36727b = num;
        this.f36728c = num2;
        this.f36729d = function0;
    }

    public /* synthetic */ b(Integer num, int i10) {
        this(false, (i10 & 2) != 0 ? Integer.valueOf(R.string.text_app_error_occuerred) : num, null, null);
    }
}
