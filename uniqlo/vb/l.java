package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class l extends gb.a {

    @NonNull
    public static final Parcelable.Creator<l> CREATOR = new p0();

    /* renamed from: a, reason: collision with root package name */
    public final List f33296a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f33297b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f33298c;

    public l(ArrayList arrayList, boolean z10, boolean z11) {
        this.f33296a = arrayList;
        this.f33297b = z10;
        this.f33298c = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, Collections.unmodifiableList(this.f33296a), false);
        gb.b.a(parcel, 2, this.f33297b);
        gb.b.a(parcel, 3, this.f33298c);
        gb.b.s(r10, parcel);
    }
}
