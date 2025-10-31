package vb;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zzbx;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class u0 extends gb.a {
    public static final Parcelable.Creator<u0> CREATOR = new v0();

    /* renamed from: a, reason: collision with root package name */
    public final zzbx f33319a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f33320b;

    /* renamed from: c, reason: collision with root package name */
    public final String f33321c;

    public u0(List list, PendingIntent pendingIntent, String str) {
        zzbx zzj;
        if (list == null) {
            zzj = zzbx.zzk();
        } else {
            zzj = zzbx.zzj(list);
        }
        this.f33319a = zzj;
        this.f33320b = pendingIntent;
        this.f33321c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.o(parcel, 1, this.f33319a);
        gb.b.l(parcel, 2, this.f33320b, i10, false);
        gb.b.m(parcel, 3, this.f33321c, false);
        gb.b.s(r10, parcel);
    }
}
