package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class n extends gb.a implements com.google.android.gms.common.api.g {

    @NonNull
    public static final Parcelable.Creator<n> CREATOR = new q0();

    /* renamed from: a, reason: collision with root package name */
    public final Status f33299a;

    /* renamed from: b, reason: collision with root package name */
    public final o f33300b;

    public n(@NonNull Status status, o oVar) {
        this.f33299a = status;
        this.f33300b = oVar;
    }

    @Override // com.google.android.gms.common.api.g
    @NonNull
    public final Status getStatus() {
        return this.f33299a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f33299a, i10, false);
        gb.b.l(parcel, 2, this.f33300b, i10, false);
        gb.b.s(r10, parcel);
    }
}
