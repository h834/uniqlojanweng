package za;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class h extends gb.a {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new a0();

    /* renamed from: a, reason: collision with root package name */
    public final l f38254a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38255b;

    /* renamed from: c, reason: collision with root package name */
    public final int f38256c;

    public h(l lVar, String str, int i10) {
        com.google.android.gms.common.internal.r.j(lVar);
        this.f38254a = lVar;
        this.f38255b = str;
        this.f38256c = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f38254a, hVar.f38254a) || !com.google.android.gms.common.internal.p.a(this.f38255b, hVar.f38255b) || this.f38256c != hVar.f38256c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f38254a, this.f38255b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f38254a, i10, false);
        gb.b.m(parcel, 2, this.f38255b, false);
        gb.b.g(parcel, 3, this.f38256c);
        gb.b.s(r10, parcel);
    }
}
