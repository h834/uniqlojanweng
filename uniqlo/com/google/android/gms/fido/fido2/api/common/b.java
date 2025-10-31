package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import java.util.Arrays;
import pe.m;
import tb.z0;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class b extends m {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new z0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final ErrorCode f8833a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8834b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8835c;

    public b(@NonNull int i10, String str, int i11) {
        try {
            this.f8833a = ErrorCode.toErrorCode(i10);
            this.f8834b = str;
            this.f8835c = i11;
        } catch (ErrorCode.UnsupportedErrorCodeException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!p.a(this.f8833a, bVar.f8833a) || !p.a(this.f8834b, bVar.f8834b) || !p.a(Integer.valueOf(this.f8835c), Integer.valueOf(bVar.f8835c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8833a, this.f8834b, Integer.valueOf(this.f8835c)});
    }

    @NonNull
    public final String toString() {
        zzam zza = zzan.zza(this);
        zza.zza("errorCode", this.f8833a.getCode());
        String str = this.f8834b;
        if (str != null) {
            zza.zzb("errorMessage", str);
        }
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 2, this.f8833a.getCode());
        gb.b.m(parcel, 3, this.f8834b, false);
        gb.b.g(parcel, 4, this.f8835c);
        gb.b.s(r10, parcel);
    }
}
