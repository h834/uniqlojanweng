package bc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class h extends gb.a implements com.google.android.gms.common.api.g {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    public final List f6697a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6698b;

    public h(ArrayList arrayList, String str) {
        this.f6697a = arrayList;
        this.f6698b = str;
    }

    @Override // com.google.android.gms.common.api.g
    public final Status getStatus() {
        if (this.f6698b != null) {
            return Status.f8485e;
        }
        return Status.f8489q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.o(parcel, 1, this.f6697a);
        gb.b.m(parcel, 2, this.f6698b, false);
        gb.b.s(r10, parcel);
    }
}
