package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.internal.ReflectedParcelable;
import gb.a;
import gb.b;
import ya.c;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
@Deprecated
/* loaded from: classes.dex */
public final class CredentialPickerConfig extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    public final int f8405a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8406b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8407c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8408d;

    public CredentialPickerConfig(int i10, int i11, boolean z10, boolean z11, boolean z12) {
        this.f8405a = i10;
        this.f8406b = z10;
        this.f8407c = z11;
        if (i10 < 2) {
            this.f8408d = true == z12 ? 3 : 1;
        } else {
            this.f8408d = i11;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        boolean z10 = true;
        b.a(parcel, 1, this.f8406b);
        b.a(parcel, 2, this.f8407c);
        int i11 = this.f8408d;
        if (i11 != 3) {
            z10 = false;
        }
        b.a(parcel, 3, z10);
        b.g(parcel, 4, i11);
        b.g(parcel, CloseCodes.NORMAL_CLOSURE, this.f8405a);
        b.s(r10, parcel);
    }
}
