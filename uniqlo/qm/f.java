package qm;

import ag.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f28562a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28563b;

    /* renamed from: c, reason: collision with root package name */
    public final int f28564c;

    /* renamed from: d, reason: collision with root package name */
    public final List<h> f28565d;

    /* renamed from: e, reason: collision with root package name */
    public final List<h> f28566e;

    public f(int i10, int i11, int i12, List<h> list) {
        this.f28562a = i10;
        this.f28563b = i11;
        this.f28564c = i12;
        this.f28565d = list;
        this.f28566e = list;
    }

    public final ArrayList a() {
        boolean z10;
        List<h> list = this.f28566e;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((h) obj).f28579a != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f28562a == fVar.f28562a && this.f28563b == fVar.f28563b && this.f28564c == fVar.f28564c && Intrinsics.a(this.f28565d, fVar.f28565d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int c10 = x.c(this.f28564c, x.c(this.f28563b, Integer.hashCode(this.f28562a) * 31, 31), 31);
        List<h> list = this.f28565d;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return c10 + hashCode;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreListBusinessModel(totalCount=");
        sb2.append(this.f28562a);
        sb2.append(", offset=");
        sb2.append(this.f28563b);
        sb2.append(", limit=");
        sb2.append(this.f28564c);
        sb2.append(", _stores=");
        return androidx.activity.b.i(sb2, this.f28565d, ")");
    }
}
