package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class g extends gb.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new z();

    /* renamed from: a, reason: collision with root package name */
    public final List f33283a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33284b;

    /* renamed from: c, reason: collision with root package name */
    public final String f33285c;

    /* renamed from: d, reason: collision with root package name */
    public final String f33286d;

    public g(int i10, String str, String str2, ArrayList arrayList) {
        this.f33283a = arrayList;
        this.f33284b = i10;
        this.f33285c = str;
        this.f33286d = str2;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GeofencingRequest[geofences=");
        sb2.append(this.f33283a);
        sb2.append(", initialTrigger=");
        sb2.append(this.f33284b);
        sb2.append(", tag=");
        sb2.append(this.f33285c);
        sb2.append(", attributionTag=");
        return a0.a.n(sb2, this.f33286d, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, this.f33283a, false);
        gb.b.g(parcel, 2, this.f33284b);
        gb.b.m(parcel, 3, this.f33285c, false);
        gb.b.m(parcel, 4, this.f33286d, false);
        gb.b.s(r10, parcel);
    }
}
