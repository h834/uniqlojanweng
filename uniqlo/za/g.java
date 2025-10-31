package za;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class g extends gb.a {

    @NonNull
    public static final Parcelable.Creator<g> CREATOR = new z();

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f38253a;

    public g(PendingIntent pendingIntent) {
        this.f38253a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        return com.google.android.gms.common.internal.p.a(this.f38253a, ((g) obj).f38253a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38253a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f38253a, i10, false);
        gb.b.s(r10, parcel);
    }
}
