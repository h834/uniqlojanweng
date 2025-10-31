package yb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class y extends gb.a implements Iterable<String> {
    public static final Parcelable.Creator<y> CREATOR = new a0();

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f37441a;

    public y(Bundle bundle) {
        this.f37441a = bundle;
    }

    public final Double X() {
        return Double.valueOf(this.f37441a.getDouble("value"));
    }

    public final Bundle Y() {
        return new Bundle(this.f37441a);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new x(this);
    }

    public final String toString() {
        return this.f37441a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.c(parcel, 2, Y(), false);
        gb.b.s(r10, parcel);
    }
}
