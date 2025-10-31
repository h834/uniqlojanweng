package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final em.j f30931a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30932b;

    public g(em.j jVar, String str) {
        this.f30931a = jVar;
        this.f30932b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f30931a, gVar.f30931a) && Intrinsics.a(this.f30932b, gVar.f30932b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        em.j jVar = this.f30931a;
        if (jVar == null) {
            hashCode = 0;
        } else {
            hashCode = jVar.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f30932b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "CategoryData(taxonomyBusinessModel=" + this.f30931a + ", selectedGender=" + this.f30932b + ")";
    }

    public g() {
        this(null, null);
    }
}
