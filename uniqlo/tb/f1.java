package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class f1 extends gb.a {
    public static final Parcelable.Creator<f1> CREATOR = new g1();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final List f31606a;

    public f1(@NonNull ArrayList arrayList) {
        com.google.android.gms.common.internal.r.j(arrayList);
        this.f31606a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        List list = f1Var.f31606a;
        List list2 = this.f31606a;
        if (!list2.containsAll(list) || !f1Var.f31606a.containsAll(list2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f31606a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, this.f31606a, false);
        gb.b.s(r10, parcel);
    }
}
