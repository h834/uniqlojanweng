package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class w0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final List<t0> f31117a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f31118b;

    /* renamed from: c, reason: collision with root package name */
    public final gp.e<?> f31119c;

    public w0() {
        throw null;
    }

    public w0(List list, s0 s0Var) {
        this.f31117a = list;
        this.f31118b = s0Var;
        this.f31119c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (Intrinsics.a(this.f31117a, w0Var.f31117a) && Intrinsics.a(this.f31118b, w0Var.f31118b) && Intrinsics.a(this.f31119c, w0Var.f31119c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        List<t0> list = this.f31117a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        s0 s0Var = this.f31118b;
        if (s0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = s0Var.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        gp.e<?> eVar = this.f31119c;
        if (eVar != null) {
            i10 = eVar.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "MediaBannerListData(horizontalList=" + this.f31117a + ", floatingTicker=" + this.f31118b + ", adapter=" + this.f31119c + ")";
    }
}
